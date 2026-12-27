package com.jeremykenedy.vortexspiral;

final class TunnelGeometry {
  private TunnelGeometry() {}

  static float[] build(int rings, int sides) {
    if (rings < 2 || rings > 128 || sides < 6 || sides > 128)
      throw new IllegalArgumentException("Invalid tunnel resolution");
    float[] points = new float[rings * sides * 12];
    int next = 0;
    for (int ring = rings - 1; ring >= 0; ring--) {
      float front = .4f + 64f * ring / rings, back = .4f + 64f * (ring + 1) / rings;
      for (int side = 0; side < sides; side++) {
        float left = (float) (Math.PI * 2 * side / sides),
            right = (float) (Math.PI * 2 * (side + 1) / sides);
        float[] cell = {
          left, front, right, front, left, back, right, front, right, back, left, back
        };
        System.arraycopy(cell, 0, points, next, cell.length);
        next += cell.length;
      }
    }
    return points;
  }
}
