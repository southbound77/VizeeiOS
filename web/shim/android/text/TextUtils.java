package android.text;

public class TextUtils { public static boolean isEmpty(CharSequence s){return s==null||s.length()==0;}
  public static String[] split(String s,String x){return s.length()==0?new String[0]:s.split(x,-1);} }
