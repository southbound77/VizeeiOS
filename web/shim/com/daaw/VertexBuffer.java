package com.daaw;
import org.teavm.jso.*;import android.opengl.GLES20;
/** 1.2's Zb1. Its colors are whole numbers kept in the bits of floats, which JavaScript does not keep: two views of one memory instead. */
public class VertexBuffer implements JW { public int b; public int f,g; public int d=0; public final int h=4; private final int length; private final JSObject mem;
  @JSBody(params="n",script="var b=new ArrayBuffer(n*4);return {f:new Float32Array(b),i:new Int32Array(b)};") private static native JSObject mem(int n); @JSBody(params={"m","i","v"},script="m.f[i]=v;") private static native void pf(JSObject m,int i,float v); @JSBody(params={"m","i","v"},script="m.i[i]=v;") private static native void pi(JSObject m,int i,int v);
  @JSBody(params="m",script="VZ.gl.bufferData(34962,m.f,35048);") private static native void all(JSObject m); @JSBody(params={"m","n"},script="VZ.gl.bufferSubData(34962,0,m.f,0,n);") private static native void some(JSObject m,int n);
  public VertexBuffer(int i,int i2){b=i2;f=i;length=i*((int)Math.ceil(i2/4.0f));mem=mem(length);int[] a=new int[1];GLES20.glGenBuffers(1,a,0);g=a[0];GLES20.glBindBuffer(34962,g);all(mem);GLES20.glBindBuffer(34962,0);}
  @Override public void a(){GLES20.glBindBuffer(34962,0);} @Override public void b(){GLES20.glBindBuffer(34962,g);if(d>0)some(mem,d);} @Override public void c(int i,int j,int k){GLES20.glDrawArrays(i,j,k);} public void f(){d=0;} public void g(){if(g!=0){GLES20.glDeleteBuffers(1,new int[]{g},0);g=0;}} public int i(){return b;}
  public void k(float v){pf(mem,d++,v);} public void l(int v){pi(mem,d++,v);} public int m(){return (length-d)*4;} public final void e(){} public void h(){} }
