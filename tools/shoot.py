"""Draws templates in Chromium at a fixed place in a song: shoot.py <out dir> <w> <h> <ids...>"""
import sys, os, http.server, threading, functools, time
from playwright.sync_api import sync_playwright
out, w, h, ids = sys.argv[1], int(sys.argv[2]), int(sys.argv[3]), [int(x) for x in sys.argv[4:]]
os.makedirs(out, exist_ok=True)
class Q(http.server.SimpleHTTPRequestHandler):
    def log_message(self, *a): pass
srv = http.server.ThreadingHTTPServer(("127.0.0.1", 0), functools.partial(Q, directory=os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "web", "page")))
threading.Thread(target=srv.serve_forever, daemon=True).start()
with sync_playwright() as p:
    b = p.chromium.launch(args=["--use-angle=swiftshader", "--enable-unsafe-swiftshader", "--autoplay-policy=no-user-gesture-required"])
    pg = b.new_page(viewport={"width": w, "height": h}); seen = {}
    def say(t):
        t = t[:400]; seen[t] = seen.get(t, 0) + 1
        if seen[t] == 1: print("  >", t)
    pg.on("console", lambda m: say(m.text)); pg.on("pageerror", lambda e: say("ERROR " + str(e)[:300] + "\n" + (e.stack or "")[:900]))
    pg.goto(f"http://127.0.0.1:{srv.server_port}/test.html")
    pg.evaluate("""async ([w,h]) => { VZ.keep=true; VZ.log=s=>console.log('eng '+s); const c=document.getElementById('c'); c.width=w; c.height=h; await VZ.boot(c);
      const a=await (await fetch('test.wav')).arrayBuffer(); VZ.setSong(await new OfflineAudioContext(2,44100,44100).decodeAudioData(a)); VZ.engine.song('1 Beat','','',1); VZ.clock=0; VZ.song.on=true; }""", [w, h])
    for i in ids:
        r = pg.evaluate("""async ([i,w,h]) => { VZ.engine.show(i); if(!VZ.sized){VZ.sized=1; VZ.engine.size(w,h);} let now=1e12; Date.now=()=>now; const t0=performance.now(); let n=0;
          for(let k=0;k<150;k++){ now+=33; VZ.clock=5000+k*33.3; try{ VZ.engine.frame(); }catch(e){ return 'FAILED at frame '+k+': '+(e.stack||e).toString().slice(0,900); } n++; if(k%10==0) await new Promise(r=>setTimeout(r,1)); }
          VZ.gl.finish(); return ((performance.now()-t0)/n).toFixed(1)+' ms a frame, gl error '+VZ.gl.getError(); }""", [i, w, h])
        print(i, r); pg.screenshot(path=f"{out}/viz_{i:02d}.png")
    b.close()
