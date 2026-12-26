package android.graphics;
import org.teavm.jso.*;
public class Paint { public enum Align{LEFT,CENTER,RIGHT} public static class FontMetricsInt{public int top,ascent,descent,bottom,leading;} public static class FontMetrics{public float top,ascent,descent,bottom,leading;}
  int color=0xff000000; float size=12, width=0; Align align=Align.LEFT; Typeface face=Typeface.DEFAULT;
  public void setColor(int c){color=c;} public void setAlpha(int a){color=(color&0xffffff)|(a<<24);} public void setAntiAlias(boolean b){} public void setFilterBitmap(boolean b){} public void setTextSize(float s){size=s;} public void setTextAlign(Align a){align=a;} public Typeface setTypeface(Typeface t){face=t==null?Typeface.DEFAULT:t;return t;} public void setStrokeWidth(float w){width=w;}
  String font(){return size+"px "+face.css;}
  @JSBody(params={"f","s","o"},script="VZ.measure(f,s,o);") static native void m(String f,String s,@JSByRef float[] o); // width, left, right, up, down, font up, font down
  float[] measure(String s){float[] o=new float[7];m(font(),s,o);return o;}
  public FontMetricsInt getFontMetricsInt(){float[] o=measure("x");FontMetricsInt f=new FontMetricsInt();f.ascent=-Math.round(o[5]);f.descent=Math.round(o[6]);f.top=-(int)Math.ceil(o[5]*1.1f);f.bottom=(int)Math.ceil(o[6]*1.1f);return f;}
  public FontMetrics getFontMetrics(){float[] o=measure("x");FontMetrics f=new FontMetrics();f.ascent=f.top=-o[5];f.descent=f.bottom=o[6];return f;} public float ascent(){return -measure("x")[5];} public float descent(){return measure("x")[6];}
  public float measureText(String s){return measure(s)[0];}
  public int getTextWidths(char[] c,int a,int n,float[] w){for(int i=0;i<n;i++)w[i]=measure(String.valueOf(c[a+i]))[0];return n;}
  public void getTextBounds(char[] c,int a,int n,Rect r){getTextBounds(new String(c,a,n),0,n,r);} public void getTextBounds(String s,int a,int b,Rect r){float[] o=measure(s.substring(a,b));r.left=(int)Math.floor(-o[1]);r.right=(int)Math.ceil(o[2]);r.top=(int)Math.floor(-o[3]);r.bottom=(int)Math.ceil(o[4]);} }
