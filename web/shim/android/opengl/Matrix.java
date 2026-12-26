package android.opengl;

public class Matrix { private static final float[] t=new float[16], u=new float[16];
  public static void setIdentityM(float[] m,int o){for(int i=0;i<16;i++)m[o+i]=i%5==0?1:0;}
  public static void multiplyMM(float[] r,int ro,float[] a,int ao,float[] b,int bo){ float[] k=new float[16]; for(int c=0;c<4;c++)for(int i=0;i<4;i++){float s=0;for(int j=0;j<4;j++)s+=a[ao+j*4+i]*b[bo+c*4+j];k[c*4+i]=s;} System.arraycopy(k,0,r,ro,16); }
  public static void translateM(float[] m,int o,float x,float y,float z){for(int i=0;i<4;i++)m[o+12+i]+=m[o+i]*x+m[o+4+i]*y+m[o+8+i]*z;}
  public static void scaleM(float[] m,int o,float x,float y,float z){for(int i=0;i<4;i++){m[o+i]*=x;m[o+4+i]*=y;m[o+8+i]*=z;}}
  public static void orthoM(float[] m,int o,float l,float r,float b,float t,float n,float f){for(int i=0;i<16;i++)m[o+i]=0;m[o]=2/(r-l);m[o+5]=2/(t-b);m[o+10]=-2/(f-n);m[o+12]=-(r+l)/(r-l);m[o+13]=-(t+b)/(t-b);m[o+14]=-(f+n)/(f-n);m[o+15]=1;}
  public static void perspectiveM(float[] m,int o,float fovy,float aspect,float n,float f){float g=1f/(float)Math.tan(fovy*(Math.PI/360));for(int i=0;i<16;i++)m[o+i]=0;m[o]=g/aspect;m[o+5]=g;m[o+10]=(f+n)/(n-f);m[o+11]=-1;m[o+14]=2*f*n/(n-f);}
  public static void rotateM(float[] m,int o,float a,float x,float y,float z){ float[] r=new float[16],q=new float[16]; float l=(float)Math.sqrt(x*x+y*y+z*z); x/=l;y/=l;z/=l; double g=Math.toRadians(a); float s=(float)Math.sin(g),c=(float)Math.cos(g),n=1-c; r[0]=x*x*n+c;r[1]=x*y*n+z*s;r[2]=x*z*n-y*s;r[4]=x*y*n-z*s;r[5]=y*y*n+c;r[6]=y*z*n+x*s;r[8]=x*z*n+y*s;r[9]=y*z*n-x*s;r[10]=z*z*n+c;r[15]=1; multiplyMM(q,0,m,o,r,0); System.arraycopy(q,0,m,o,16); } }
