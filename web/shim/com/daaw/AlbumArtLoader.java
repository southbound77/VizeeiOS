package com.daaw;

import android.graphics.*; import android.net.Uri;
/** The order of the Android app's AlbumArtLoader (1.2's E3.q): the song's own picture, one that ships with the app, else the letter art. */
public final class AlbumArtLoader {
  public static void q(final Uri uri,final String artPath,final String name,final InterfaceC7381pY cb,int i,int i2,final int flags,final int color,final C6265lY key){
    int a=i2,c=i; if(c<2)c=Math.max(2,Math.max(i,i2)); final int w=c; if(a<2)a=Math.max(2,Math.max(w,a)); final int h=a;
    com.southbound.vizeeweb.Main.later(()->{ String text=uri==null?"":uri.toString(); BitmapRef ref=null;
      try { Bitmap b=text.isEmpty()?null:BitmapFactory.named("song:art"); if(b!=null) ref=new BitmapRef(b); else { String path=(flags&4)!=0?"file://":artPath; int res=AbstractC4152e10.a(path); if(path!=null&&path.startsWith("local:")) b=BitmapFactory.named(path); else if(res>0) b=BitmapFactory.named(com.southbound.vizeeweb.Res.name(res)); if(b==null&&res<=0) b=letters(name,w,h,flags,color);
        ref=b==null?null:new BitmapRef(AbstractC2975Zm.d(b,key,new C7027oF0(null),new C7027oF0(null))); } } catch(Throwable t){ System.out.println("picture "+artPath+": "+t); }
      cb.b(ref==null?new BitmapRef(null):ref,text,artPath); }); }
  private static Bitmap letters(String n,int w,int h,int flags,int color){ if(n==null||n.length()==0)return null; float[] f=new float[3]; AbstractC6338ln.g(color,f); if(f[2]>0.99f)f[1]=1; int al=Color.alpha(color); float e=XS0.e(n.charAt(0))*360f+((flags&1)!=0?15:0),v=f[2];
    return XS0.c(w,h,n,AbstractC6338ln.o(AbstractC6338ln.a(new float[]{e,0.2f,1f}),(flags&2)!=0?0:255),AbstractC6338ln.o(AbstractC6338ln.a(new float[]{e,0.9f,0.6f*v}),al),AbstractC6338ln.o(AbstractC6338ln.a(new float[]{(((int)e)+30)%360,0.9f,v*0.4f}),al),null); } }
