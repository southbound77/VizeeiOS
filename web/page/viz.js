// Your own visualizers: .viz files (a zip with scene.json and its pictures, or plain text), kept in the app's own store.
window.Viz = (() => {
  const open = () => new Promise((ok, no) => { const r = indexedDB.open("vizee", 1); r.onupgradeneeded = () => r.result.createObjectStore("viz", { keyPath: "id", autoIncrement: true }); r.onsuccess = () => ok(r.result); r.onerror = () => no(r.error); });
  const run = async (mode, f) => { const db = await open(); return new Promise((ok, no) => { const t = db.transaction("viz", mode), r = f(t.objectStore("viz")); t.oncomplete = () => { db.close(); ok(r.result); }; t.onerror = t.onabort = () => { db.close(); no(t.error); }; }); };
  const unzip = async buf => {
    const d = new DataView(buf), u = new Uint8Array(buf), out = {}; let e = u.length - 22; while (e >= 0 && d.getUint32(e, true) !== 0x06054b50) e--;
    if (e < 0) throw new Error("broken zip");
    for (let i = d.getUint32(e + 16, true), n = d.getUint16(e + 10, true); n > 0; n--) {
      const how = d.getUint16(i + 10, true), size = d.getUint32(i + 20, true), len = d.getUint16(i + 28, true), at = d.getUint32(i + 42, true), name = new TextDecoder().decode(u.subarray(i + 46, i + 46 + len));
      const from = at + 30 + d.getUint16(at + 26, true) + d.getUint16(at + 28, true), raw = u.slice(from, from + size);
      if (!name.endsWith("/")) out[name.split("/").pop()] = how === 0 ? raw : new Uint8Array(await new Response(new Blob([raw]).stream().pipeThrough(new DecompressionStream("deflate-raw"))).arrayBuffer());
      i += 46 + len + d.getUint16(i + 30, true) + d.getUint16(i + 32, true);
    }
    return out;
  };
  return {
    list: () => run("readonly", s => s.getAllKeys()).catch(() => []), get: id => run("readonly", s => s.get(id)), remove: id => run("readwrite", s => s.delete(id)),
    // the same order as ThemePackageIO: scene.json, else the last .json in it
    add: async file => {
      const buf = await file.arrayBuffer(), u = new Uint8Array(buf), zip = u[0] === 80 && u[1] === 75, files = zip ? await unzip(buf) : {}; let scene;
      if (zip) { const k = files["scene.json"] ? "scene.json" : Object.keys(files).filter(n => n.toLowerCase().endsWith(".json")).pop(); if (!k) throw new Error("no scene"); scene = new TextDecoder().decode(files[k]); delete files[k]; } else scene = new TextDecoder().decode(u);
      JSON.parse(scene); return run("readwrite", s => s.add({ name: file.name.replace(/\.[^.]+$/, ""), scene, files }));
    },
    show: async id => {
      const v = await Viz.get(id), pics = {}; if (!v) throw new Error("gone");
      await Promise.all(Object.entries(v.files).map(async ([n, b]) => { const url = URL.createObjectURL(new Blob([b])); try { const i = new Image(); i.src = url; await i.decode(); pics[n] = i; } catch (e) {} finally { URL.revokeObjectURL(url); } }));
      VZ.local = pics; VZ.engine.load(v.scene); return v;
    }
  };
})();
