package com.jeremykenedy.vortexspiral;

import static org.junit.Assert.*;

import org.junit.Test;

public class TunnelGeometryTest {
  @Test
  public void geometryHasContinuousSeamsFiniteCoordinatesAndFarToNearOrdering() {
    float[] mesh = TunnelGeometry.build(80, 72);
    assertEquals(80 * 72 * 12, mesh.length);
    float last = 65;
    for (int cell = 0; cell < mesh.length; cell += 12) {
      for (int i = 0; i < 12; i++) assertTrue(Float.isFinite(mesh[cell + i]));
      assertTrue(mesh[cell + 1] <= last);
      last = mesh[cell + 1];
      assertTrue(mesh[cell] >= 0 && mesh[cell + 2] > mesh[cell]);
      assertTrue(mesh[cell + 5] > mesh[cell + 1]);
      assertEquals(mesh[cell], mesh[cell + 10], 0);
      assertEquals(mesh[cell + 2], mesh[cell + 8], 0);
    }
    TunnelGeometry.build(2, 6);
    TunnelGeometry.build(128, 128);
  }

  @Test
  public void rejectsUnsafeAllocationSizes() {
    for (int[] size : new int[][] {{1, 6}, {129, 6}, {2, 5}, {2, 129}}) {
      try {
        TunnelGeometry.build(size[0], size[1]);
        fail("Unsafe mesh accepted");
      } catch (IllegalArgumentException expected) {
      }
    }
  }
}
