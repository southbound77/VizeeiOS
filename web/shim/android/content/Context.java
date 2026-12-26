package android.content;

public class Context {
  private final android.content.res.Resources r = new android.content.res.Resources();
  public android.content.res.Resources getResources(){return r;}
  public android.content.res.AssetManager getAssets(){return new android.content.res.AssetManager();}
  public Context getApplicationContext(){return this;}
  public java.io.File getCacheDir(){return new java.io.File("/tmp");}
  public String getString(int i){return "";}
}
