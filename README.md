# Vizee Player for iOS

An early version: open a song, watch any of the 18 built-in visualizers move to it.

- `web/engine`: the visualizer engine, copied from the Android app by `tools/sync_engine.py` (the few changed lines are listed there)
- `web/shim`: small stand-ins for the parts of Android the engine uses
- `web/page`: the app's screen; `build.sh` compiles the engine into `engine.js`
- `ios`: the iPhone app around it; `ios/build.sh` makes the unsigned `Vizee.ipa` on a Mac

The visualizer engine, templates and their pictures belong to their original owner (Daaw).
