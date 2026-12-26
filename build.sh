#!/bin/bash
# engine -> web/page/engine.js ; usage: build.sh [Android repo to copy the engine from]
cd "$(dirname "$0")"; [ -n "$1" ] && { python3 tools/sync_engine.py "$1" || exit 1; }
cd web; for i in 1 2 3 4 5; do gradle generateJavaScript -q --max-workers=2 >/tmp/tv.log 2>&1 && { cp build/generated/teavm/js/engine.js page/; ls -la page/engine.js; exit 0; }; grep -q "429\|Could not find\|Could not HEAD\|Could not GET" /tmp/tv.log || break; gradle --stop >/dev/null 2>&1; rm -rf ~/.gradle/caches/modules-2/metadata-*; sleep 10; done
grep -vE "^Picked|^\s*$|^Note" /tmp/tv.log | sed 's#.*/web/##' | grep -E "error|not found|^    at com.daaw" | head -50; exit 1
