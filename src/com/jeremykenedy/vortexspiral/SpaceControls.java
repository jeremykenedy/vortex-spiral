package com.jeremykenedy.vortexspiral;

final class SpaceControls {
  static final String[][] VALUES = {
    {"material", "Tunnel surface", "iridescent", "iridescent|chrome|obsidian|luminous"},
    {"camera", "Camera motion", "glide", "straight|glide|orbit"},
    {"lens", "Field of view", "wide", "cinema|wide|ultrawide"},
    {"tunnel", "Tunnel shape", "round", "round|hexagon|fluted"},
    {"fog", "Depth haze", "soft", "off|soft|deep"},
    {"particles", "Traveling dust", "balanced", "off|sparse|balanced|dense"},
    {"twist", "Twist amount", "medium", "gentle|medium|strong"},
    {"quality", "Frame rate", "balanced", "eco|balanced|smooth"},
    {"show_clock", "Floating clock", "off", "off|on"}
  };

  private SpaceControls() {}

  static boolean supported(String key, String value) {
    for (String[] row : VALUES)
      if (row[0].equals(key)) {
        for (String candidate : row[3].split("\\|")) if (candidate.equals(value)) return true;
      }
    return false;
  }

  static int index(String key, String value) {
    for (String[] row : VALUES)
      if (row[0].equals(key)) {
        String[] choices = row[3].split("\\|");
        for (int i = 0; i < choices.length; i++) if (choices[i].equals(value)) return i;
        return java.util.Arrays.asList(choices).indexOf(row[2]);
      }
    return 0;
  }
}
