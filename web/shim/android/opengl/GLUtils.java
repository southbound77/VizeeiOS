package android.opengl;
import org.teavm.jso.*;
public class GLUtils { @JSBody(params={"t","l","c"},script="VZ.texCanvas(t,l,c);") private static native void up(int t,int l,JSObject c); public static void texImage2D(int t,int l,android.graphics.Bitmap b,int x){up(t,l,b.c);} }
