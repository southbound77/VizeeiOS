package android.graphics;
import org.teavm.jso.*;
public class Canvas { private final Bitmap b; public Canvas(Bitmap b){this.b=b;}
  @JSBody(params={"c","v","m"},script="VZ.fill(c,v,m);") static native void fill(JSObject c,int v,int m); @JSBody(params={"c","s","x","y","f","v","a"},script="VZ.textAt(c,s,x,y,f,v,a);") static native void txt(JSObject c,String s,float x,float y,String f,int v,int a);
  @JSBody(params={"c","s","x","y","w","h"},script="var g=c.getContext('2d');g.imageSmoothingEnabled=true;g.imageSmoothingQuality='high';g.drawImage(s,x,y,w,h);") static native void img(JSObject c,JSObject s,float x,float y,float w,float h);
  public void drawColor(int v){fill(b.c,v,2);} public void drawColor(int v,PorterDuff.Mode m){fill(b.c,v,m.ordinal());} public void drawText(char[] c,int a,int n,float x,float y,Paint p){drawText(new String(c,a,n),x,y,p);} public void drawText(String s,float x,float y,Paint p){txt(b.c,s,x,y,p.font(),p.color,p.align.ordinal());}
  public void drawBitmap(Bitmap s,Rect r,RectF d,Paint p){img(b.c,s.c,d.left,d.top,d.width(),d.height());} public void drawLine(float a,float c,float d,float e,Paint p){} public void drawCircle(float x,float y,float r,Paint p){} }
