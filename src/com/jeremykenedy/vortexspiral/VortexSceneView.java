package com.jeremykenedy.vortexspiral;

import android.content.Context;
import android.content.SharedPreferences;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import java.nio.FloatBuffer;
import java.util.Random;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

final class VortexSceneView extends GLSurfaceView implements GLSurfaceView.Renderer {
  private final SharedPreferences prefs;
  private final VortexOptions options;
  private final Handler frames = new Handler(Looper.getMainLooper());
  private final SpaceGpu gpu;
  private final FloatBuffer mesh, dust;
  private final int material, camera, lens, tunnel, fog, particles, twist, interval, vertices;
  private final boolean clock;
  private int width, height, surface, sparks;
  private long start;
  private boolean running;
  private final Runnable next =
      new Runnable() {
        @Override
        public void run() {
          if (running) {
            requestRender();
            frames.postDelayed(this, interval);
          }
        }
      };

  VortexSceneView(Context context) {
    super(context);
    gpu = new SpaceGpu(context);
    prefs = PreferenceManager.getDefaultSharedPreferences(context);
    options =
        VortexOptions.resolve(
            prefs.getString("density", "handful"),
            prefs.getString("motion", "normal"),
            prefs.getString("color", "cyan"),
            prefs.getString("brightness", "balanced"),
            prefs.getString("shape", "tight"),
            prefs.getBoolean("randomize_all", false),
            new Random());
    material = setting("material");
    camera = setting("camera");
    lens = setting("lens");
    tunnel = setting("tunnel");
    fog = setting("fog");
    particles = new int[] {0, 80, 180, 360}[setting("particles")];
    twist = setting("twist");
    interval = new int[] {50, 33, 16}[setting("quality")];
    clock = "on".equals(prefs.getString("show_clock", "off"));
    float[] data = TunnelGeometry.build(80, 72);
    vertices = data.length / 2;
    mesh = SpaceGpu.floats(data);
    data = new float[particles * 4];
    Random random = new Random(26091);
    for (int i = 0; i < data.length; i += 4) {
      data[i] = random.nextFloat() * 6.283185f;
      data[i + 1] = random.nextFloat() * 64;
      data[i + 2] = .2f + random.nextFloat() * .7f;
      data[i + 3] = random.nextFloat();
    }
    dust = SpaceGpu.floats(data);
    setEGLContextClientVersion(2);
    setRenderer(this);
    setRenderMode(RENDERMODE_WHEN_DIRTY);
    setPreserveEGLContextOnPause(true);
  }

  private int setting(String key) {
    return SpaceControls.index(key, prefs.getString(key, ""));
  }

  void start() {
    if (running) return;
    start = SystemClock.uptimeMillis();
    onResume();
    running = true;
    frames.post(next);
  }

  void stop() {
    running = false;
    frames.removeCallbacks(next);
    onPause();
  }

  @Override
  public void onSurfaceCreated(GL10 gl, EGLConfig config) {
    surface = SpaceGpu.program(TUNNEL, LIGHTING);
    sparks = SpaceGpu.program(DUST, GLOW);
    gpu.createClock();
  }

  @Override
  public void onSurfaceChanged(GL10 gl, int w, int h) {
    width = w;
    height = h;
    GLES20.glViewport(0, 0, w, h);
  }

  private void uniforms(int program, float time) {
    SpaceGpu.value(program, "uTime", time * options.speed);
    SpaceGpu.value(program, "uAspect", width / (float) height);
    SpaceGpu.value(program, "uScale", height / 1080f);
    SpaceGpu.value(program, "uLens", new float[] {1.65f, 1.2f, .85f}[lens]);
    SpaceGpu.value(program, "uCamera", camera);
    SpaceGpu.value(
        program, "uTwist", new float[] {.24f, .54f, .95f}[twist] * (options.open ? .65f : 1));
    SpaceGpu.value(program, "uArms", options.count);
    SpaceGpu.value(program, "uShape", tunnel);
    SpaceGpu.value(program, "uFog", fog);
    SpaceGpu.value(program, "uMaterial", material);
    SpaceGpu.value(program, "uBrightness", options.brightness);
    SpaceGpu.value(program, "uPalette", options.palette);
  }

  @Override
  public void onDrawFrame(GL10 gl) {
    if (height == 0) return;
    float time = (SystemClock.uptimeMillis() - start) / 1000f;
    GLES20.glClearColor(.001f, .002f, .008f, 1);
    GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
    GLES20.glDisable(GLES20.GL_BLEND);
    GLES20.glDisable(GLES20.GL_CULL_FACE);
    GLES20.glDisable(GLES20.GL_DEPTH_TEST);
    GLES20.glUseProgram(surface);
    uniforms(surface, time);
    SpaceGpu.attribute(surface, "aParam", mesh, 2);
    GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, vertices);
    GLES20.glEnable(GLES20.GL_BLEND);
    GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
    GLES20.glUseProgram(sparks);
    uniforms(sparks, time);
    SpaceGpu.attribute(sparks, "aDust", dust, 4);
    GLES20.glDrawArrays(GLES20.GL_POINTS, 0, particles);
    GLES20.glDisable(GLES20.GL_BLEND);
    if (clock) gpu.clock(width, height, time);
  }

  private static final String TUNNEL =
      "attribute vec2 aParam;uniform float uTime,uAspect,uLens,uCamera,uTwist,uArms,uShape;varying vec3 vPosition,vNormal;varying vec2 vSurface;"
          + "void main(){float a=aParam.x,z=aParam.y;float wave=a*uArms+z*uTwist-uTime*.72;float radius=3.4+.23*cos(wave);if(uShape==1.)radius=3.3/cos(mod(a+3.14159265/6.,6.2831853/6.)-3.14159265/6.);if(uShape==2.)radius+=.35*cos(a*12.+z*.15);vec2 p=vec2(cos(a),sin(a))*radius;float travel=z+uTime*1.8;p+=vec2(sin(travel*.085),cos(travel*.071))*.8;float side=uCamera==0.?0.:.45;p-=vec2(sin(uTime*.16),cos(uTime*.13))*side;if(uCamera==2.)p=mat2(cos(uTime*.09),-sin(uTime*.09),sin(uTime*.09),cos(uTime*.09))*p;vPosition=vec3(p,z);vNormal=normalize(vec3(-cos(a),-sin(a),-.07*sin(wave)));vSurface=vec2(a,z);gl_Position=vec4(p.x*uLens/uAspect,p.y*uLens,z*.98-.2,z);}";
  private static final String LIGHTING =
      "precision highp float;uniform float uTime,uTwist,uArms,uPalette,uBrightness,uMaterial,uFog;varying vec3 vPosition,vNormal;varying vec2 vSurface;"
          + "vec3 pal(float x){vec3 a=vec3(.05,.55,.95),b=vec3(.45,.12,.85);if(uPalette==1.){a=vec3(.95,.10,.55);b=vec3(.10,.60,.95);}if(uPalette==2.){a=vec3(.05,.85,.45);b=vec3(.03,.35,.65);}if(uPalette==3.){a=vec3(1.,.50,.12);b=vec3(.25,.60,1.);}return mix(a,b,.5+.5*sin(x));}"
          + "void main(){float a=vSurface.x,z=vSurface.y;float track=a*uArms+z*uTwist-uTime*.72;float rib=pow(.5+.5*cos(track),18.);float stripe=pow(.5+.5*cos(track),4.);float rings=pow(.5+.5*cos(z*1.7+uTime*3.),30.);vec3 normal=normalize(vNormal);vec3 view=normalize(-vPosition);vec3 light=normalize(vec3(sin(uTime*.12)*2.,cos(uTime*.17)*2.,7.)-vPosition);float diffuse=max(0.,dot(normal,light));float spec=pow(max(0.,dot(reflect(-light,normal),view)),36.);float fresnel=pow(1.-max(0.,dot(normal,view)),3.);vec3 tint=pal(a*.7+z*.06+uTime*.09);vec3 base=mix(vec3(.018,.025,.048),tint*.22,stripe);if(uMaterial==1.)base=vec3(.16,.19,.24);if(uMaterial==2.)base=vec3(.009,.013,.023);float emission=uMaterial==3.?1.3:.65;vec3 col=base*(.22+diffuse*.8)+tint*(rib*emission+rings*.04)+vec3(.65,.83,1.)*spec*.65+tint*fresnel*.1;float scratch=sin(a*270.+sin(z*13.))*.5+.5;col+=scratch*.007*diffuse;float glow=exp(-length(vPosition.xy)*.5)*.03;col+=tint*glow;float haze=1.-exp(-z*(uFog==0.?.008:uFog==1.?.028:.052));col=mix(col,vec3(.004,.009,.028),haze);float fade=(1.-smoothstep(48.,64.,z));col*=fade*uBrightness;col=col/(1.+col*.45);gl_FragColor=vec4(pow(max(col,vec3(0.)),vec3(.82)),1.);}";
  private static final String DUST =
      "attribute vec4 aDust;uniform float uTime,uAspect,uLens,uScale,uCamera;varying float vAlpha;void main(){float z=.8+mod(aDust.y-uTime*2.8,62.);float a=aDust.x+uTime*.06;vec2 p=vec2(cos(a),sin(a))*aDust.z*3.;p+=vec2(sin((z+uTime*1.8)*.085),cos((z+uTime*1.8)*.071))*.8;if(uCamera>0.)p-=vec2(sin(uTime*.16),cos(uTime*.13))*.45;if(uCamera==2.)p=mat2(cos(uTime*.09),-sin(uTime*.09),sin(uTime*.09),cos(uTime*.09))*p;gl_Position=vec4(p.x*uLens/uAspect,p.y*uLens,z*.98-.2,z);gl_PointSize=max(1.,(2.+aDust.w*5.)*uScale*8./z);vAlpha=smoothstep(0.,2.,z)*(1.-smoothstep(35.,62.,z))*(.1+aDust.w*.3);}";
  private static final String GLOW =
      "precision highp float;varying float vAlpha;void main(){vec2 p=gl_PointCoord-.5;float a=exp(-dot(p,p)*35.)*vAlpha;gl_FragColor=vec4(vec3(.5,.77,1.)*a,a);}";
}
