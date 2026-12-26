package com.southbound.vizeeweb;
import org.teavm.jso.*;
import com.daaw.*; import com.daaw.avee.comp.Visualizer.VisualizerViewCore; import java.util.ArrayDeque;
/** Runs the engine in a page: VZ.start(id), VZ.show(id), VZ.size(w,h), VZ.frame() */
public class Main {
  private static final ArrayDeque<Runnable> todo=new ArrayDeque<>(); private static VisualizerViewCore view; private static int id=14; private static String custom=null;
  public static void later(Runnable r){todo.add(r);} @JSBody(params="s",script="VZ.log&&VZ.log(s);") public static native void log(String s); @JSBody(script="return VZ.playing();") static native boolean playing(); @JSBody(script="return VZ.duration();") static native double duration();
  @JSFunctor public interface I extends JSObject{void run(int a);} @JSFunctor public interface II extends JSObject{void run(int a,int b);} @JSFunctor public interface V extends JSObject{void run();} @JSFunctor public interface S4 extends JSObject{void run(String t,String a,String b,int n);} @JSFunctor public interface S1 extends JSObject{void run(String s);}
  @JSBody(params={"a","b","c","d","e"},script="VZ.engine={show:a,size:b,frame:c,song:d,load:e};VZ.ready&&VZ.ready();") static native void export(I show,II size,V frame,S4 song,S1 load);
  private static ThemeData theme(){ if(custom!=null)return ThemeData.fromJson(custom); return BuiltinThemes.getInstance().b(id); }
  public static void main(String[] a){
    VisualizerController.install(new VisualizerController.Host(){ public int currentVisId(){return id;} public ThemeData currentTheme(){return theme();} public boolean prefBool(String k,boolean d){return d;} public int audioVisOffsetMs(){return 10;} public boolean globalSession(){return true;} public boolean isPlaying(){return playing();} public long durationMs(){return (long)duration();} public long positionMs(){return (long)AveeAudio.positionMs();} public java.io.File workspaceDir(int i){return null;} public String savedThemeJson(int i){return null;} public void saveTheme(int i,ThemeData t){} });
    export(n->{id=n;custom=null;if(view!=null)view.setThemeElementsUiTh(theme());},(w,h)->{ if(view==null){view=new VisualizerViewCore(new android.app.Activity(),null);VisualizerController.get().attach(view);view.renderer.onSurfaceCreated(null,null);} view.renderer.onSurfaceChanged(null,w,h);},()->{ if(view==null)return; for(int n=todo.size();n>0;n--)todo.poll().run(); view.frame(); },
      (t,ar,al,n)->VisualizerController.track=new VisualizerController.TrackInfo(android.net.Uri.parse("song:"+n),-1,t,al,ar,"song:"+n), s->{ThemeData.fromJson(s);custom=s;if(view!=null)view.setThemeElementsUiTh(theme());});
  } }
