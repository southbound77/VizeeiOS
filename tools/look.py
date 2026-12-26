import sys, http.server, threading, functools, os
from playwright.sync_api import sync_playwright
class Q(http.server.SimpleHTTPRequestHandler):
    def log_message(self,*a): pass
s=http.server.ThreadingHTTPServer(("127.0.0.1",0),functools.partial(Q,directory=sys.argv[1])); threading.Thread(target=s.serve_forever,daemon=True).start()
with sync_playwright() as p:
    b=p.chromium.launch(args=["--use-angle=swiftshader","--enable-unsafe-swiftshader","--autoplay-policy=no-user-gesture-required"]); 
    pg=b.new_page(viewport={"width":393,"height":852}); seen=set()
    pg.on("console",lambda m: m.text in seen or (seen.add(m.text), print(" >",m.text[:300]))); pg.on("pageerror",lambda e: print("ERR",e))
    pg.goto(f"http://127.0.0.1:{s.server_port}/index.html"); pg.wait_for_timeout(4000); pg.screenshot(path="/tmp/look1.png")
    pg.set_input_files("#file", sys.argv[2]); pg.wait_for_timeout(4000); pg.screenshot(path="/tmp/look2.png"); print(pg.evaluate("[VZ.fps,VZ.position(),VZ.song.on,document.getElementById('title').textContent,VZ.gl.getError(),!!VZ.art]"))
    pg.click("#next"); pg.wait_for_timeout(1500); pg.click("#play"); print(pg.evaluate("[VZ.song.on,document.getElementById('name').textContent]")); pg.click("#play"); pg.wait_for_timeout(6500); pg.screenshot(path="/tmp/look3.png"); print(pg.evaluate("[document.body.className,VZ.gl.getError()]"))
    pg.set_viewport_size({"width":852,"height":393}); pg.goto(f"http://127.0.0.1:{s.server_port}/index.html#demo9"); pg.reload(); pg.wait_for_timeout(6000); pg.screenshot(path="/tmp/look4.png"); b.close()
