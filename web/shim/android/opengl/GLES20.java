package android.opengl;
import org.teavm.jso.*;
/** Android's OpenGL ES 2 calls on the page's WebGL. */
public class GLES20 {
  @JSBody(params={"p0"},script="VZ.gl.activeTexture(p0);") public static native void glActiveTexture(int p0);
  @JSBody(params={"p0","p1"},script="VZ.gl.attachShader(VZ.P[p0],VZ.S[p1]);") public static native void glAttachShader(int p0,int p1);
  @JSBody(params={"p0","p1"},script="VZ.gl.bindBuffer(p0,(VZ.B[p1]||null));") public static native void glBindBuffer(int p0,int p1);
  @JSBody(params={"p0","p1"},script="VZ.gl.bindFramebuffer(p0,(VZ.F[p1]||null));") public static native void glBindFramebuffer(int p0,int p1);
  @JSBody(params={"p0","p1"},script="VZ.gl.bindTexture(p0,(VZ.T[p1]||null));") public static native void glBindTexture(int p0,int p1);
  @JSBody(params={"p0","p1"},script="VZ.gl.blendFunc(p0,p1);") public static native void glBlendFunc(int p0,int p1);
  @JSBody(params={"p0"},script="VZ.gl.clear(p0);") public static native void glClear(int p0);
  @JSBody(params={"p0","p1","p2","p3"},script="VZ.gl.clearColor(p0,p1,p2,p3);") public static native void glClearColor(float p0,float p1,float p2,float p3);
  @JSBody(params={"p0"},script="VZ.gl.compileShader(VZ.S[p0]);") public static native void glCompileShader(int p0);
  @JSBody(params={"p0"},script="if(!p0)return;VZ.gl.deleteProgram(VZ.P[p0]);") public static native void glDeleteProgram(int p0);
  @JSBody(params={"p0"},script="if(!p0)return;VZ.gl.deleteShader(VZ.S[p0]);") public static native void glDeleteShader(int p0);
  @JSBody(params={"p0","p1"},script="VZ.gl.detachShader(VZ.P[p0],VZ.S[p1]);") public static native void glDetachShader(int p0,int p1);
  @JSBody(params={"p0"},script="if(p0>=0)VZ.gl.disableVertexAttribArray(p0);") public static native void glDisableVertexAttribArray(int p0);
  @JSBody(params={"p0","p1","p2"},script="VZ.gl.drawArrays(p0,p1,p2);") public static native void glDrawArrays(int p0,int p1,int p2);
  @JSBody(params={"p0"},script="if(p0==3553)return;VZ.gl.enable(p0);") public static native void glEnable(int p0);
  @JSBody(params={"p0"},script="if(p0==3553)return;VZ.gl.disable(p0);") public static native void glDisable(int p0);
  @JSBody(params={"p0"},script="if(p0>=0)VZ.gl.enableVertexAttribArray(p0);") public static native void glEnableVertexAttribArray(int p0);
  @JSBody(params={},script="VZ.gl.flush();") public static native void glFinish();
  @JSBody(params={"p0"},script="VZ.gl.generateMipmap(p0);") public static native void glGenerateMipmap(int p0);
  @JSBody(params={"p0"},script="VZ.gl.linkProgram(VZ.P[p0]);") public static native void glLinkProgram(int p0);
  @JSBody(params={"p0","p1"},script="VZ.gl.pixelStorei(p0,p1);") public static native void glPixelStorei(int p0,int p1);
  @JSBody(params={"p0","p1","p2"},script="VZ.gl.texParameteri(p0,p1,p2);") public static native void glTexParameteri(int p0,int p1,int p2);
  @JSBody(params={"p0"},script="VZ.gl.useProgram(VZ.P[p0]||null);") public static native void glUseProgram(int p0);
  @JSBody(params={"p0","p1","p2","p3"},script="VZ.gl.viewport(p0,p1,p2,p3);") public static native void glViewport(int p0,int p1,int p2,int p3);
  @JSBody(params={"p0","p1"},script="VZ.gl.uniform1f(VZ.U[p0],p1);") public static native void glUniform1f(int p0,float p1);
  @JSBody(params={"p0","p1"},script="VZ.gl.uniform1i(VZ.U[p0],p1);") public static native void glUniform1i(int p0,int p1);
  @JSBody(params={"p0","p1","p2"},script="VZ.gl.uniform2f(VZ.U[p0],p1,p2);") public static native void glUniform2f(int p0,float p1,float p2);
  @JSBody(params={"p0","p1","p2","p3"},script="VZ.gl.uniform3f(VZ.U[p0],p1,p2,p3);") public static native void glUniform3f(int p0,float p1,float p2,float p3);
  @JSBody(params={"p0","p1","p2","p3","p4"},script="VZ.gl.uniform4f(VZ.U[p0],p1,p2,p3,p4);") public static native void glUniform4f(int p0,float p1,float p2,float p3,float p4);
  @JSBody(params="t",script="return VZ.make(t);") private static native int make(int t); @JSBody(params={"t","i"},script="VZ.drop(t,i);") private static native void drop(int t,int i);
  private static void gen(int t,int n,int[] a,int o){for(int i=0;i<n;i++)a[o+i]=make(t);} private static void del(int t,int n,int[] a,int o){for(int i=0;i<n;i++)drop(t,a[o+i]);}
  public static void glGenTextures(int n,int[] a,int o){gen(0,n,a,o);} public static void glGenBuffers(int n,int[] a,int o){gen(1,n,a,o);} public static void glGenFramebuffers(int n,int[] a,int o){gen(2,n,a,o);}
  public static void glDeleteTextures(int n,int[] a,int o){del(0,n,a,o);} public static void glDeleteBuffers(int n,int[] a,int o){del(1,n,a,o);} public static void glDeleteFramebuffers(int n,int[] a,int o){del(2,n,a,o);}
  @JSBody(script="return VZ.make(3);") public static native int glCreateProgram(); @JSBody(params="t",script="return VZ.shader(t);") public static native int glCreateShader(int t);
  @JSBody(params={"s","x"},script="VZ.source(s,x);") public static native void glShaderSource(int s,String x);
  @JSBody(params={"p","i","n"},script="VZ.gl.bindAttribLocation(VZ.P[p],i,n);") public static native void glBindAttribLocation(int p,int i,String n);
  @JSBody(params="t",script="return VZ.gl.checkFramebufferStatus(t);") public static native int glCheckFramebufferStatus(int t);
  @JSBody(params={"t","a","x","i","l"},script="VZ.gl.framebufferTexture2D(t,a,x,VZ.T[i]||null,l);") public static native void glFramebufferTexture2D(int t,int a,int x,int i,int l);
  @JSBody(params={"p","n"},script="return VZ.gl.getAttribLocation(VZ.P[p],n);") public static native int glGetAttribLocation(int p,String n);
  @JSBody(params={"p","n"},script="return VZ.uniform(p,n);") public static native int glGetUniformLocation(int p,String n);
  @JSBody(params="p",script="return VZ.gl.getProgramInfoLog(VZ.P[p])||'';") public static native String glGetProgramInfoLog(int p); @JSBody(params="p",script="return VZ.gl.getShaderInfoLog(VZ.S[p])||'';") public static native String glGetShaderInfoLog(int p);
  @JSBody(params={"p","n"},script="return +VZ.gl.getProgramParameter(VZ.P[p],n)|0;") private static native int pp(int p,int n); @JSBody(params={"p","n"},script="return +VZ.gl.getShaderParameter(VZ.S[p],n)|0;") private static native int sp(int p,int n); @JSBody(params="n",script="return +VZ.gl.getParameter(n)|0;") private static native int gp(int n);
  public static void glGetProgramiv(int p,int n,int[] a,int o){a[o]=n==35722||n==35719?64:n==35716?0:pp(p,n);} public static void glGetShaderiv(int p,int n,int[] a,int o){a[o]=n==35716?0:sp(p,n);} public static void glGetIntegerv(int n,int[] a,int o){a[o]=gp(n);}
  @JSBody(params={"k","p","i"},script="VZ.info=k?VZ.gl.getActiveUniform(VZ.P[p],i):VZ.gl.getActiveAttrib(VZ.P[p],i);return VZ.info?VZ.info.name:'';") private static native String act(boolean k,int p,int i); @JSBody(script="return VZ.info?VZ.info.size:0;") private static native int isz(); @JSBody(script="return VZ.info?VZ.info.type:0;") private static native int ity();
  private static void active(boolean k,int p,int i,int[] l,int lo,int[] s,int so,int[] t,int to,byte[] n,int no){String x=act(k,p,i);int c=Math.min(x.length(),n.length-no-1);for(int j=0;j<c;j++)n[no+j]=(byte)x.charAt(j);if(no+c<n.length)n[no+c]=0;if(l!=null)l[lo]=c;s[so]=isz();t[to]=ity();}
  public static void glGetActiveAttrib(int p,int i,int b,int[] l,int lo,int[] s,int so,int[] t,int to,byte[] n,int no){active(false,p,i,l,lo,s,so,t,to,n,no);} public static void glGetActiveUniform(int p,int i,int b,int[] l,int lo,int[] s,int so,int[] t,int to,byte[] n,int no){active(true,p,i,l,lo,s,so,t,to,n,no);}
  @JSBody(params={"u","t","m","o"},script="VZ.gl.uniformMatrix4fv(VZ.U[u],false,m.subarray?m.subarray(o,o+16):m);") private static native void um(int u,boolean t,@JSByRef float[] m,int o); public static void glUniformMatrix4fv(int u,int n,boolean t,float[] m,int o){um(u,t,m,o);}
  @JSBody(params={"i","n","t","z","s","o"},script="if(i>=0)VZ.gl.vertexAttribPointer(i,n,t,z,s,o);") public static native void glVertexAttribPointer(int i,int n,int t,boolean z,int s,int o);
  @JSBody(params={"i","n","s","a"},script="VZ.client(i,n,s,a);") private static native void client(int i,int n,int s,@JSByRef float[] a);
  public static void glVertexAttribPointer(int i,int n,int t,boolean z,int s,java.nio.Buffer b){java.nio.FloatBuffer f=((java.nio.FloatBuffer)b).duplicate();f.position(0);float[] a=new float[f.remaining()];f.get(a);client(i,n,s,a);}
  @JSBody(params={"m","a"},script="VZ.elements(m,a);") private static native void el(int m,@JSByRef short[] a); public static void glDrawElements(int m,int n,int t,java.nio.Buffer b){java.nio.ShortBuffer f=((java.nio.ShortBuffer)b).duplicate();f.position(0);short[] a=new short[n];f.get(a);el(m,a);}
  @JSBody(params={"t","l","i","w","h","b","f","y"},script="VZ.gl.texImage2D(t,l,i,w,h,b,f,y,null);") private static native void ti(int t,int l,int i,int w,int h,int b,int f,int y); public static void glTexImage2D(int t,int l,int i,int w,int h,int b,int f,int y,java.nio.Buffer x){ti(t,l,i,w,h,b,f,y);}
  public static void glReadPixels(int a,int b,int c,int d,int e,int f,java.nio.Buffer x){}
}
