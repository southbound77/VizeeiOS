// Title, artist, album and cover out of an mp3 (ID3v2) or m4a, from the file's own bytes.
window.readTags = buf => {
  const d = new DataView(buf), u = new Uint8Array(buf), out = {}, str = (a, n) => String.fromCharCode(...u.subarray(a, a + n));
  try {
    if (str(0, 3) === "ID3") {
      const v = u[3], sync = i => u[i] << 21 | u[i + 1] << 14 | u[i + 2] << 7 | u[i + 3], end = Math.min(u.length, 10 + sync(6)); let i = 10;
      if (u[5] & 64) i += v === 4 ? sync(10) : d.getUint32(10) + 4;
      const text = (e, b) => new TextDecoder(["windows-1252", "utf-16", "utf-16be", "utf-8"][e] || "utf-8").decode(b).replace(/\0+$/, "").split("\0")[0];
      while (i + 10 < end) {
        const id = v === 2 ? str(i, 3) : str(i, 4), n = v === 2 ? u[i + 3] << 16 | u[i + 4] << 8 | u[i + 5] : v === 4 ? sync(i + 4) : d.getUint32(i + 4), h = v === 2 ? 6 : 10;
        if (!/^[A-Z0-9]{3,4}$/.test(id) || n <= 0 || i + h + n > u.length) break;
        const b = u.subarray(i + h, i + h + n), key = { TIT2: "title", TT2: "title", TPE1: "artist", TP1: "artist", TALB: "album", TAL: "album" }[id];
        if (key) out[key] = text(b[0], b.subarray(1));
        if ((id === "APIC" || id === "PIC") && !out.cover) {
          let k = 1; if (id === "PIC") k = 4; else { while (b[k]) k++; k++; } k++;
          if (b[0] === 1 || b[0] === 2) { while (k + 1 < b.length && (b[k] || b[k + 1])) k += 2; k += 2; } else { while (b[k]) k++; k++; }
          out.cover = new Blob([b.slice(k)]);
        }
        i += h + n;
      }
    } else if (str(4, 4) === "ftyp") {
      const walk = (a, z) => { while (a + 8 <= z) { let n = d.getUint32(a); const t = str(a + 4, 4); if (n === 0) n = z - a; if (n < 8 || a + n > z) return; const q = a + 8;
        if (["moov", "udta", "ilst"].includes(t)) walk(q, a + n); else if (t === "meta") walk(q + 4, a + n);
        else { const key = { "\u00a9nam": "title", "\u00a9ART": "artist", "\u00a9alb": "album", covr: "cover" }[t]; if (key && str(q + 4, 4) === "data") { const b = u.slice(q + 16, q + d.getUint32(q)); out[key] = key === "cover" ? new Blob([b]) : new TextDecoder().decode(b); } }
        a += n; } };
      walk(0, u.length);
    }
  } catch (e) {}
  return out;
};
