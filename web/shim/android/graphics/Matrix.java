package android.graphics;

public class Matrix { float a=1,b=0,c=0,d=1,e=0,f=0; public void reset(){a=d=1;b=c=e=f=0;}
  private void post(float A,float B,float C,float D,float E,float F){ float na=A*a+C*b,nb=B*a+D*b,nc=A*c+C*d,nd=B*c+D*d,ne=A*e+C*f+E,nf=B*e+D*f+F; a=na;b=nb;c=nc;d=nd;e=ne;f=nf; }
  public boolean postRotate(float g){double r=Math.toRadians(g);float s=(float)Math.sin(r),k=(float)Math.cos(r);post(k,s,-s,k,0,0);return true;} public boolean postTranslate(float x,float y){post(1,0,0,1,x,y);return true;}
  public boolean invert(Matrix o){float t=a*d-b*c; if(t==0)return false; o.a=d/t;o.b=-b/t;o.c=-c/t;o.d=a/t;o.e=(c*f-d*e)/t;o.f=(b*e-a*f)/t;return true;} }
