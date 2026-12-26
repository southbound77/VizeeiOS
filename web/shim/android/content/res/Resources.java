package android.content.res;
import org.teavm.jso.*;
public class Resources {
  public java.io.InputStream openRawResource(int id){ return new java.io.ByteArrayInputStream(text(com.southbound.vizeeweb.Res.name(id)).getBytes(java.nio.charset.StandardCharsets.UTF_8)); }
  @JSBody(params="n", script="return VZ.text(n);") private static native String text(String n);
  public android.util.DisplayMetrics getDisplayMetrics(){return new android.util.DisplayMetrics();}
  public String getString(int i){return "";}
}
