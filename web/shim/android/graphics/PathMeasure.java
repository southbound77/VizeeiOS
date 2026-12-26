package android.graphics;

public class PathMeasure { private Path p; private int i=0; private float[] at; private java.util.List<float[]> pts; private boolean force;
  public PathMeasure(){} public void setPath(Path p,boolean close){this.p=p;force=close;i=0;load();}
  private void load(){ pts=null;at=null; if(p==null||i>=p.contours.size())return; pts=new java.util.ArrayList<>(p.contours.get(i)); float[] a=pts.get(0),z=pts.get(pts.size()-1); if(force&&(a[0]!=z[0]||a[1]!=z[1]))pts.add(a); at=new float[pts.size()]; for(int k=1;k<at.length;k++){float dx=pts.get(k)[0]-pts.get(k-1)[0],dy=pts.get(k)[1]-pts.get(k-1)[1];at[k]=at[k-1]+(float)Math.sqrt(dx*dx+dy*dy);} }
  public float getLength(){return at==null?0:at[at.length-1];} public boolean nextContour(){i++;load();return at!=null;}
  public boolean getPosTan(float d,float[] pos,float[] tan){ if(at==null||getLength()<=0)return false; d=Math.max(0,Math.min(getLength(),d)); int lo=1,hi=at.length-1; while(lo<hi){int m=(lo+hi)/2; if(at[m]<d)lo=m+1;else hi=m;} float[] a=pts.get(lo-1),b=pts.get(lo); float n=at[lo]-at[lo-1],t=n<=0?0:(d-at[lo-1])/n; if(pos!=null){pos[0]=a[0]+(b[0]-a[0])*t;pos[1]=a[1]+(b[1]-a[1])*t;} if(tan!=null&&n>0){tan[0]=(b[0]-a[0])/n;tan[1]=(b[1]-a[1])/n;} return true; } }
