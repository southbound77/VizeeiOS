#!/bin/bash
# On a Mac: ios/build.sh -> out/Vizee.ipa (unsigned: whoever installs it signs it) and out/sim/Vizee.app for the simulator
set -euo pipefail; cd "$(dirname "$0")/.."; rm -rf out; mkdir -p out/Payload out/sim
app() { # folder, sdk, target, platform
  local a="$1/Vizee.app"; mkdir -p "$a/page"
  xcrun --sdk "$2" swiftc -O -parse-as-library -swift-version 5 -target "$3" -o "$a/Vizee" ios/App.swift
  cp ios/Info.plist ios/icons/*.png "$a/"; cp web/page/{index.html,assets.js,glue.js,tags.js,viz.js,engine.js} "$a/page/"
  local v; v=$(xcrun --sdk "$2" --show-sdk-version)
  /usr/libexec/PlistBuddy -c "Add :CFBundleSupportedPlatforms array" -c "Add :CFBundleSupportedPlatforms:0 string $4" -c "Add :DTPlatformName string $2" -c "Add :DTSDKName string $2$v" -c "Add :DTPlatformVersion string $v" "$a/Info.plist"
  plutil -convert binary1 "$a/Info.plist"; printf 'APPL????' > "$a/PkgInfo"
}
app out/Payload iphoneos arm64-apple-ios16.0 iPhoneOS
app out/sim iphonesimulator $(uname -m)-apple-ios16.0-simulator iPhoneSimulator
(cd out && zip -qry Vizee.ipa Payload); ls -la out/Vizee.ipa; lipo -info out/Payload/Vizee.app/Vizee
