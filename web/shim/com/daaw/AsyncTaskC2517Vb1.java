package com.daaw;

/** One thread in a web page: what 1.2 does beside the drawing is done between two frames. */
public class AsyncTaskC2517Vb1 implements HX { public interface b { void a(Object obj, boolean z); } public interface c { Object a(AsyncTaskC2517Vb1 t); } public interface Runs { void execute(Runnable r); }
  public static final Runs j=new Runs(){ public void execute(Runnable r){ com.southbound.vizeeweb.Main.later(r);} }; private final c c; private boolean done; private Object v;
  public AsyncTaskC2517Vb1(c c){this.c=c;} public void a(b x){ if(!done){v=c.a(this);done=true;} x.a(v,false);} public void b(b x){a(x);} public boolean cancel(boolean z){return false;} public boolean isCancelled(){return false;} }
