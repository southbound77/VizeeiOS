package android.graphics;
import org.teavm.jso.*;
public class Typeface { public final String css; public static final Typeface DEFAULT=new Typeface("Roboto, -apple-system, sans-serif"); public Typeface(String c){css=c;}
  public static Typeface createFromAsset(android.content.res.AssetManager a,String p){ if(!has(p)) throw new RuntimeException("Font asset not found "+p); return new Typeface("'"+p+"'"); } @JSBody(params="p",script="return VZ.hasFont(p);") private static native boolean has(String p);
  public boolean equals(Object o){return o instanceof Typeface&&((Typeface)o).css.equals(css);} public int hashCode(){return css.hashCode();} }
