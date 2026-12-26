// The page side of the engine: WebGL objects by number, 2D canvases as Android's Bitmaps, and the song's samples.
(() => {
const A = window.VIZEE_ASSETS, VZ = window.VZ = { T: {}, B: {}, F: {}, P: {}, S: {}, U: [], next: 1 };
const pics = {}, fonts = new Set();
VZ.name = i => A.names[i - 1] || "";
VZ.text = n => A.text[n.split("/").pop()] || "";
VZ.canvas = (w, h) => { const c = document.createElement("canvas"); c.width = Math.max(1, w); c.height = Math.max(1, h); c.getContext("2d", { willReadFrequently: w * h <= 65536 }); return c; };
VZ.picture = n => { if (n.startsWith("local:")) { const s = VZ.local && VZ.local[n.slice(6)]; if (!s) return null; const c = VZ.canvas(s.width, s.height); c.getContext("2d").drawImage(s, 0, 0); return c; } if (n === "song:art" ? !VZ.art : !pics[n.split("/").pop()]) return null; const s = n === "song:art" ? VZ.art : pics[n.split("/").pop()]; const c = VZ.canvas(s.width, s.height); c.getContext("2d").drawImage(s, 0, 0); return c; };
VZ.hasFont = p => fonts.has(p);
VZ.setPixels = (c, p, o, s, x, y, w, h) => { const d = new ImageData(w, h), q = d.data; for (let j = 0, k = 0; j < h; j++) for (let i = 0; i < w; i++, k += 4) { const v = p[o + j * s + i]; q[k] = v >> 16 & 255; q[k + 1] = v >> 8 & 255; q[k + 2] = v & 255; q[k + 3] = v >>> 24; } c.getContext("2d").putImageData(d, x, y); };
VZ.getPixels = (c, p, o, s, x, y, w, h) => { const q = c.getContext("2d").getImageData(x, y, w, h).data; for (let j = 0, k = 0; j < h; j++) for (let i = 0; i < w; i++, k += 4) p[o + j * s + i] = q[k + 3] << 24 | q[k] << 16 | q[k + 1] << 8 | q[k + 2]; };
// drawing one picture onto another, stretched smoothly. These live here because TeaVM can rename a "var" inside @JSBody onto a parameter
VZ.copy = (d, s, x, y, w, h, dw, dh) => { const g = d.getContext("2d"); g.imageSmoothingEnabled = true; g.imageSmoothingQuality = "high"; g.drawImage(s, x, y, w, h, 0, 0, dw, dh); };
VZ.img = (c, s, x, y, w, h) => { const g = c.getContext("2d"); g.imageSmoothingEnabled = true; g.imageSmoothingQuality = "high"; g.drawImage(s, x, y, w, h); };
const css = v => `rgba(${v >> 16 & 255},${v >> 8 & 255},${v & 255},${(v >>> 24) / 255})`;
VZ.fill = (c, v, m) => { const g = c.getContext("2d"); if (m < 2) g.clearRect(0, 0, c.width, c.height); if (m > 0) { g.fillStyle = css(v); g.fillRect(0, 0, c.width, c.height); } };
VZ.textAt = (c, s, x, y, f, v, a) => { const g = c.getContext("2d"); g.font = f; g.fillStyle = css(v); g.textAlign = ["left", "center", "right"][a]; g.fillText(s, x, y); };
const ruler = document.createElement("canvas").getContext("2d");
VZ.measure = (f, s, o) => { ruler.font = f; const m = ruler.measureText(s); o[0] = m.width; o[1] = m.actualBoundingBoxLeft; o[2] = m.actualBoundingBoxRight; o[3] = m.actualBoundingBoxAscent; o[4] = m.actualBoundingBoxDescent; o[5] = m.fontBoundingBoxAscent; o[6] = m.fontBoundingBoxDescent; };
VZ.make = t => { const g = VZ.gl, i = VZ.next++; if (t === 0) VZ.T[i] = g.createTexture(); else if (t === 1) VZ.B[i] = g.createBuffer(); else if (t === 2) VZ.F[i] = g.createFramebuffer(); else VZ.P[i] = g.createProgram(); return i; };
VZ.drop = (t, i) => { const g = VZ.gl, k = [VZ.T, VZ.B, VZ.F][t]; if (!k[i]) return; if (t === 0) g.deleteTexture(k[i]); else if (t === 1) g.deleteBuffer(k[i]); else g.deleteFramebuffer(k[i]); delete k[i]; };
VZ.shader = t => { const i = VZ.next++; VZ.S[i] = VZ.gl.createShader(t); return i; };
// WebGL is stricter than phones about these two; the shaders are 1.2's otherwise
VZ.source = (s, x) => VZ.gl.shaderSource(VZ.S[s], x);
VZ.uniform = (p, n) => { const u = VZ.gl.getUniformLocation(VZ.P[p], n); if (!u) return -1; VZ.U.push(u); return VZ.U.length - 1; };
VZ.texCanvas = (t, l, c) => { const g = VZ.gl; g.pixelStorei(g.UNPACK_PREMULTIPLY_ALPHA_WEBGL, true); g.texImage2D(t, l, g.RGBA, g.RGBA, g.UNSIGNED_BYTE, c); g.pixelStorei(g.UNPACK_PREMULTIPLY_ALPHA_WEBGL, false); };
let quad, index; // WebGL has no vertices in the program's own memory
VZ.client = (i, n, s, a) => { if (i < 0) return; const g = VZ.gl; quad = quad || g.createBuffer(); g.bindBuffer(34962, quad); g.bufferData(34962, a, 35048); g.vertexAttribPointer(i, n, 5126, false, s, 0); g.bindBuffer(34962, null); };
VZ.elements = (m, a) => { const g = VZ.gl; index = index || g.createBuffer(); g.bindBuffer(34963, index); g.bufferData(34963, new Uint16Array(a), 35048); g.drawElements(m, a.length, 5123, 0); g.bindBuffer(34963, null); };
// ---- the song
const S = VZ.song = { buf: null, src: null, from: 0, at: 0, on: false };
VZ.audio = () => S.ctx = S.ctx || new (window.AudioContext || window.webkitAudioContext)();
VZ.playing = () => S.on; VZ.duration = () => S.buf ? S.buf.duration * 1000 : 0; VZ.rate = () => S.buf ? S.buf.sampleRate : 44100;
VZ.position = () => VZ.clock != null ? VZ.clock : !S.buf ? 0 : 1000 * Math.min(S.buf.duration, S.on ? Math.max(0, S.at + S.ctx.currentTime - S.from - (S.ctx.outputLatency || 0)) : S.at);
VZ.samples = (at, n, ch, out) => { if (!S.buf) return -1; const l = S.L, r = S.R; at = Math.floor(at); for (let i = 0; i < n; i++) { const k = at + i, a = k < 0 || k >= l.length ? 0 : l[k], b = k < 0 || k >= r.length ? 0 : r[k];
  if (ch === 1) out[i] = Math.max(-32768, Math.min(32767, (a + b) * 16384)); else { out[2 * i] = Math.max(-32768, Math.min(32767, a * 32768)); out[2 * i + 1] = Math.max(-32768, Math.min(32767, b * 32768)); } } return n; };
VZ.setSong = buf => { VZ.pause(); S.buf = buf; S.L = buf.getChannelData(0); S.R = buf.numberOfChannels > 1 ? buf.getChannelData(1) : S.L; S.at = 0; };
VZ.play = () => { if (!S.buf || S.on) return; VZ.audio().resume(); if (S.at >= S.buf.duration - .05) S.at = 0; const s = S.src = S.ctx.createBufferSource(); s.buffer = S.buf; s.connect(S.ctx.destination); s.onended = () => { if (S.src === s) { S.at = S.buf.duration; S.on = false; S.src = null; VZ.changed && VZ.changed(); } }; s.start(0, S.at); S.from = S.ctx.currentTime; S.on = true; VZ.changed && VZ.changed(); };
VZ.pause = () => { if (!S.on) return; const p = VZ.position() / 1000, s = S.src; S.src = null; S.on = false; S.at = p; try { s.stop(); } catch (e) {} VZ.changed && VZ.changed(); };
VZ.seek = t => { const on = S.on; VZ.pause(); S.at = t; if (on) VZ.play(); };
// ---- start
VZ.boot = async canvas => {
  VZ.gl = canvas.getContext("webgl2", { alpha: false, antialias: false, depth: false, preserveDrawingBuffer: !!VZ.keep, powerPreference: "high-performance" });
  if (!VZ.gl) throw new Error("WebGL 2 is not available");
  await Promise.all(Object.entries(A.pics).map(async ([n, u]) => { const i = new Image(); i.src = u; await i.decode(); pics[n] = i; }));
  await Promise.all(Object.entries(A.fonts).map(async ([n, d]) => { const f = new FontFace(n, Uint8Array.from(atob(d), c => c.charCodeAt(0))); await f.load(); document.fonts.add(f); fonts.add(n); }));
  main([]);
};
})();
