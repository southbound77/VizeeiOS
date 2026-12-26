package android.graphics;

import java.util.*;
/** Lines and curves, cut into short straight pieces as they come. */
public class Path { final List<List<float[]>> contours=new ArrayList<>(); final List<Boolean> closed=new ArrayList<>(); private float x,y,sx,sy; private boolean open=false;
  private List<float[]> cur(){ if(!open){contours.add(new ArrayList<>());closed.add(false);contours.get(contours.size()-1).add(new float[]{x,y});sx=x;sy=y;open=true;} return contours.get(contours.size()-1); }
  public void moveTo(float a,float b){x=a;y=b;open=false;} public void rMoveTo(float a,float b){moveTo(x+a,y+b);} public void lineTo(float a,float b){cur().add(new float[]{a,b});x=a;y=b;} public void rLineTo(float a,float b){lineTo(x+a,y+b);}
  public void cubicTo(float a,float b,float c,float d,float e,float f){float px=x,py=y;cur();int n=32;for(int i=1;i<=n;i++){float t=(float)i/n,u=1-t;lineTo(u*u*u*px+3*u*u*t*a+3*u*t*t*c+t*t*t*e,u*u*u*py+3*u*u*t*b+3*u*t*t*d+t*t*t*f);}}
  public void close(){ if(open){ float ex=sx,ey=sy; if(x!=ex||y!=ey) lineTo(ex,ey); closed.set(closed.size()-1,true); x=ex;y=ey; open=false; } }
  public void arcTo(RectF r,float from,float sweep){int n=Math.max(2,(int)Math.ceil(Math.abs(sweep)/4));boolean had=open||x!=0||y!=0;for(int i=0;i<=n;i++){double t=Math.toRadians(from+sweep*i/n);float a=r.centerX()+(float)Math.cos(t)*r.width()/2,b=r.centerY()+(float)Math.sin(t)*r.height()/2;if(i==0&&!had)moveTo(a,b);else lineTo(a,b);}}
  public void transform(Matrix m){for(List<float[]> l:contours)for(float[] p:l){float a=p[0],b=p[1];p[0]=m.a*a+m.c*b+m.e;p[1]=m.b*a+m.d*b+m.f;} float a=x,b=y;x=m.a*a+m.c*b+m.e;y=m.b*a+m.d*b+m.f;a=sx;b=sy;sx=m.a*a+m.c*b+m.e;sy=m.b*a+m.d*b+m.f;} }
