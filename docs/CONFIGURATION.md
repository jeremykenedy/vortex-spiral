# Configuration

Open Vortex Spiral from the TV launcher and use the remote to change a choice. Values are saved locally and loaded when a screensaver session starts. Random values are selected once per session.

| Setting | Options | Default |
| --- | --- | --- |
| Spiral arms | A few, a handful, many, a ton, random | A handful |
| Movement | Slow, natural, fast, random | Natural |
| Color palette | Glacial blue, synthwave, neon green, solar gold, random | Glacial blue |
| Glow brightness | Dim, balanced, bright, random | Balanced |
| Spiral winding | Tight, open, random | Tight |
| Randomize all settings each start | Off, on | Off |

The exported provider authority is `com.jeremykenedy.vortexspiral.settings`. Query `content://com.jeremykenedy.vortexspiral.settings/schema` for keys, labels, defaults, types, choices, and random support. Query `content://com.jeremykenedy.vortexspiral.settings/settings` for current values. Update the settings URI with `ContentValues` named `key` and `value`. Unsupported values fail closed. Boolean values use the strings `true` and `false`.

The provider exposes visual preferences only. It does not expose device or identity data, and the app does not make network requests.

## Camera and rendering controls

New controls are explicit choices. They are saved locally and listed in the settings provider schema. The original randomize switch selects the original scene controls. Camera and rendering choices stay as saved.

| Control | Choices | Default |
| --- | --- | --- |
| Tunnel surface | iridescent, chrome, obsidian, luminous | iridescent |
| Camera motion | straight, glide, orbit | glide |
| Field of view | cinema, wide, ultrawide | wide |
| Tunnel shape | round, hexagon, fluted | round |
| Depth haze | off, soft, deep | soft |
| Traveling dust | off, sparse, balanced, dense | balanced |
| Twist amount | gentle, medium, strong | medium |
| Frame rate | eco, balanced, smooth | balanced |
| Floating clock | off, on | off |

Eco requests 20 frames per second, Balanced requests 30, and Smooth requests 60. Actual performance depends on the TV. Use Eco if the frame pacing is uneven. The scene stops requesting frames while its Activity or dream is paused.
