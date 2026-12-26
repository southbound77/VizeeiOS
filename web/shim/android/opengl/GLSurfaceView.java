package android.opengl;

public class GLSurfaceView extends android.view.View {
  public interface Renderer { void onDrawFrame(javax.microedition.khronos.opengles.GL10 g); void onSurfaceChanged(javax.microedition.khronos.opengles.GL10 g,int w,int h); void onSurfaceCreated(javax.microedition.khronos.opengles.GL10 g,javax.microedition.khronos.egl.EGLConfig c); }
  public final java.util.ArrayDeque<Runnable> todo=new java.util.ArrayDeque<>(); private final android.content.Context c; public Renderer renderer;
  public GLSurfaceView(android.content.Context c,android.util.AttributeSet a){this.c=c;} public android.content.Context getContext(){return c;}
  public void setEGLContextClientVersion(int i){} public void setEGLConfigChooser(boolean b){} public void setRenderer(Renderer r){renderer=r;}
  public void queueEvent(Runnable r){todo.add(r);} public void post(Runnable r){todo.add(r);} public void requestRender(){}
  public void frame(){ Runnable r; while((r=todo.poll())!=null) r.run(); renderer.onDrawFrame(null); } }
