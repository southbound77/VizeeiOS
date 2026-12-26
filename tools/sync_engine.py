"""Copies the visualizer engine (1.2.252's own classes) out of the Android repo into web/engine and packs its pictures, fonts,
shaders and templates into web/page/assets.js. Only the few lines in PATCHES differ from the Android app.
usage: sync_engine.py <Android repo> (built once, so that its classes can be listed)"""
import base64, collections, glob, json, os, re, shutil, subprocess, sys
A = os.path.abspath(sys.argv[1]); HERE = os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "web"); os.chdir(HERE)
C = A + "/app/build/intermediates/javac/debug/compileDebugJavaWithJavac/classes"
SRC = A + "/app/src/main/java/"
ROOTS = ["com.daaw.VisualizerRenderer", "com.daaw.BuiltinThemes", "com.daaw.VisualizerController", "com.daaw.XS0", "com.daaw.AbstractC2975Zm", "com.daaw.AbstractC4152e10", "com.daaw.NoopErrorReporter", "com.daaw.AbstractC1869Pb1"]
# written anew in web/shim, or not needed there
OURS = {"com.daaw." + x for x in "AsyncTaskC2517Vb1 HX AveeAudio AlbumArtLoader VisualizerVideoExporter CustomizeVisDialog C3847cv StatusBarUtils VertexBuffer AbstractC0441Bk1 SoftwareRenderTarget".split()} | {"com.daaw.avee.a"}
PATCHES = {
 "com.daaw.IO0": [("new ThreadPoolExecutor(iMax, iMax, 1L, this.Z, this.Y)", "null"), ("int iMax = Math.max(1, this.X - 3);", "int iMax = 1;"), ("public ThreadPoolExecutor a0;", "public AsyncTaskC2517Vb1.Runs a0;"), ("import java.util.concurrent.ThreadPoolExecutor;\n", ""), ("import java.util.concurrent.LinkedBlockingQueue;\n", ""), ("new LinkedBlockingQueue()", "null"), ("c5954kS0Arr[i13].b();", "if (i13 < 0) throw new InterruptedException();")],
  "com.daaw.PropertyGroup": [("jSONObject.keys().next()", "(String) jSONObject.keys().next()")],
 # one thread in a web page: the engine's own way of working without helpers ("newest features" off)
 "com.daaw.VisualizerController": [("Integer.valueOf((!VisualizerVideoExporter.b0() && host.prefBool(\"pref_enableNewestFeatures\", true) ? 1 : 0) | 2)", "Integer.valueOf(0)"), ("rootElementE.y(this.v, null, null);", ""), ("rootElementE.bindRenderTarget(this.v, null);", "")],
}
out = subprocess.run(["jdeps", "-v", "-filter:none", "-cp", C, C], capture_output=True, text=True).stdout
deps = collections.defaultdict(set)
for l in out.splitlines():
    m = re.match(r"\s+(\S+)\s+->\s+(\S+)", l)
    if m: deps[m[1].split("$")[0]].add(m[2].split("$")[0])
seen, todo = set(ROOTS), list(ROOTS)
while todo:
    for y in deps[todo.pop()]:
        if y.startswith("com.daaw.") and y not in seen and y not in OURS and os.path.exists(SRC + y.replace(".", "/") + ".java"): seen.add(y); todo.append(y)
shutil.rmtree("engine", ignore_errors=True)
names = collections.defaultdict(set)
for c in sorted(seen):
    p = c.replace(".", "/") + ".java"; s = open(SRC + p, encoding="utf-8").read()
    for a, b in PATCHES.get(c, []):
        assert a in s, (c, a); s = s.replace(a, b)
    if c in ("com.daaw.HO0", "com.daaw.IO0"):   # the branch that leaves the work to a second thread; never taken here
        s, n = re.subn(r"        s\(\);\n        try \{\n            float\[\] fArr = .*?\n        this\.c\.offer\([^\n]*\n", "", s, flags=re.S); assert n == 1, c
    s = re.sub(r"\((\w+)\[\]\[\]\) Array\.newInstance\(\(Class<\?>\) \w+\.(?:TYPE|class), ([^,]+), ([^)]+)\)", r"new \1[\2][\3]", s)
    for t, n in re.findall(r"\bR\.(drawable|raw|string|dimen|id|layout|color)\.(\w+)", s): names[t].add(n)
    os.makedirs(os.path.dirname("engine/" + p), exist_ok=True); open("engine/" + p, "w", encoding="utf-8").write(s)
ids, table = {}, []
for t in sorted(names):
    for n in sorted(names[t]): ids[t, n] = len(table) + 1; table.append(t + "/" + n)
for pkg in ("com.southbound.aveecooler", "com.daaw.avee"):
    os.makedirs("engine/" + pkg.replace(".", "/"), exist_ok=True)
    with open("engine/" + pkg.replace(".", "/") + "/R.java", "w") as f:
        f.write(f"package {pkg};\npublic final class R {{\n")
        for t in sorted(names): f.write(f"  public static final class {t} {{\n" + "".join(f"    public static final int {n} = {ids[t, n]};\n" for n in sorted(names[t])) + "  }\n")
        f.write("}\n")
def find(kind, n):
    for m in ("app", "vizengine"):
        for d in ("-nodpi", "", "-xhdpi", "-xxhdpi", "-hdpi", "-mdpi"):
            for f in glob.glob(f"{A}/{m}/src/main/res/{kind}{d}/{n}.*"):
                if not f.endswith(".xml"): return f
MIME = {"png": "image/png", "jpg": "image/jpeg", "webp": "image/webp", "gif": "image/gif"}
text, pics, missing = {}, {}, []
for (t, n), i in ids.items():
    if t not in ("raw", "drawable"): continue
    f = find(t, n)
    if f is None: missing.append(t + "/" + n); continue
    if t == "raw":
        if f.endswith((".json", ".frag", ".vert")): text[n] = open(f, encoding="utf-8").read()
    else: pics[n] = f"data:{MIME[f.rsplit('.', 1)[1]]};base64," + base64.b64encode(open(f, "rb").read()).decode()
for f in glob.glob(A + "/*/src/main/assets/templates/visualizer_*.json"): text.setdefault(os.path.basename(f)[:-5], open(f, encoding="utf-8").read())
for f in glob.glob(A + "/*/src/main/assets/templates/*.*"):
    if f.endswith((".frag", ".vert")): text.setdefault(os.path.basename(f).split(".")[0], open(f, encoding="utf-8").read())
fonts = {"fonts/" + os.path.basename(f): base64.b64encode(open(f, "rb").read()).decode() for f in glob.glob(A + "/*/src/main/assets/fonts/*.*")}
os.makedirs("page", exist_ok=True)
json.dump({"names": table, "text": text, "pics": pics, "fonts": fonts}, open("/tmp/assets.json", "w"))
open("page/assets.js", "w").write("window.VIZEE_ASSETS=" + open("/tmp/assets.json").read() + ";\n")
print(len(seen), "classes;", len(text), "texts,", len(pics), "pictures,", len(fonts), "fonts; without a file:", missing, "; assets.js", os.path.getsize("page/assets.js") // 1024, "KB")
