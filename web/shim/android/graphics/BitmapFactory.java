package android.graphics;
import org.teavm.jso.*;
public class BitmapFactory { @JSBody(params="n",script="return VZ.picture(n);") static native JSObject pic(String n); @JSBody(params="c",script="return c.width;") static native int w(JSObject c); @JSBody(params="c",script="return c.height;") static native int h(JSObject c);
  public static Bitmap decodeResource(android.content.res.Resources r,int id){return named(com.southbound.vizeeweb.Res.name(id));}
  public static Bitmap named(String n){JSObject c=pic(n);return c==null?null:new Bitmap(c,w(c),h(c));} }
