package com.daaw;
import org.teavm.jso.*;
import com.daaw.avee.comp.playback.AudioSampleBuffer;
/** The song's samples at the time being heard, filled in the way 1.2's Dt0.c / fh.d do it. */
public final class AveeAudio { @JSBody(params={"at","n","ch","out"},script="return VZ.samples(at,n,ch,out);") private static native int take(double at,int n,int ch,@JSByRef short[] out); @JSBody(script="return VZ.rate();") private static native int rate(); @JSBody(script="return VZ.position();") public static native double positionMs();
  public static AudioSampleBuffer read(AudioSampleBuffer o,AudioSampleBuffer.g r){ if(o==null)return null; int rate=rate(); long us=(r.g<0?(long)(positionMs()*1000):r.g); o.k=false;o.m=us;o.o=0;o.p=Long.MAX_VALUE;o.q=Long.MIN_VALUE; o.d(rate,r.a,r.d,AbstractC1869Pb1.c(r.c,rate)); long from=r.b*1000L+us; int got=take(from/1000000.0*rate,o.b(),o.b,o.c); if(got<0)return o;
    short lo=0,hi=0;float sum=0;for(int i=0;i<got;i++){short s=o.c[i*o.b];if(s<lo)lo=s;if(s>hi)hi=s;sum+=s*s;} o.k=true;o.l=got;o.n=AbstractC1869Pb1.e(got,rate)+from;o.d=lo;o.e=hi;o.g=(float)Math.sqrt(sum/o.b());o.a=true;return o; }
  public static AudioSampleBuffer readExportAside(AudioSampleBuffer a,AudioSampleBuffer.g b){return a;} }
