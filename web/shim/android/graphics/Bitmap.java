package android.graphics;
import org.teavm.jso.*;
/** A 2D canvas of the page. Its pixels are Android's: 0xAARRGGBB, not premultiplied. */
public class Bitmap { public enum Config{ALPHA_8,RGB_565,ARGB_4444,ARGB_8888} public final JSObject c; private final int w,h;
  public Bitmap(JSObject c,int w,int h){this.c=c;this.w=w;this.h=h;}
  @JSBody(params={"w","h"},script="return VZ.canvas(w,h);") static native JSObject make(int w,int h);
  @JSBody(params={"c","p","o","s","x","y","w","h"},script="VZ.setPixels(c,p,o,s,x,y,w,h);") static native void put(JSObject c,@JSByRef int[] p,int o,int s,int x,int y,int w,int h);
  @JSBody(params={"c","p","o","s","x","y","w","h"},script="VZ.getPixels(c,p,o,s,x,y,w,h);") static native void take(JSObject c,@JSByRef int[] p,int o,int s,int x,int y,int w,int h);
  @JSBody(params={"d","s","x","y","w","h","dw","dh"},script="var g=d.getContext('2d');g.imageSmoothingEnabled=true;g.imageSmoothingQuality='high';g.drawImage(s,x,y,w,h,0,0,dw,dh);") static native void copy(JSObject d,JSObject s,int x,int y,int w,int h,int dw,int dh);
  public static Bitmap createBitmap(int w,int h,Config k){return new Bitmap(make(w,h),w,h);}
  public static Bitmap createBitmap(int[] p,int o,int s,int w,int h,Config k){Bitmap b=createBitmap(w,h,k);put(b.c,p,o,s,0,0,w,h);return b;}
  public static Bitmap createBitmap(Bitmap s,int x,int y,int w,int h){Bitmap b=createBitmap(w,h,null);copy(b.c,s.c,x,y,w,h,w,h);return b;}
  public static Bitmap createScaledBitmap(Bitmap s,int w,int h,boolean f){if(w==s.w&&h==s.h)return s;Bitmap b=createBitmap(w,h,null);copy(b.c,s.c,0,0,s.w,s.h,w,h);return b;}
  public Bitmap copy(Config k,boolean m){return createBitmap(this,0,0,w,h);} public int getWidth(){return w;} public int getHeight(){return h;} public Config getConfig(){return Config.ARGB_8888;} public int getByteCount(){return w*h*4;}
  public void recycle(){} public boolean isRecycled(){return false;} public void eraseColor(int v){new Canvas(this).drawColor(v,PorterDuff.Mode.SRC);}
  public void setPixels(int[] p,int o,int s,int x,int y,int w,int h){put(c,p,o,s,x,y,w,h);} public void getPixels(int[] p,int o,int s,int x,int y,int w,int h){take(c,p,o,s,x,y,w,h);}
  public void setPixel(int x,int y,int v){put(c,new int[]{v},0,1,x,y,1,1);} public int getPixel(int x,int y){int[] p=new int[1];take(c,p,0,1,x,y,1,1);return p[0];} public void setHasAlpha(boolean b){} public boolean hasAlpha(){return true;} }
