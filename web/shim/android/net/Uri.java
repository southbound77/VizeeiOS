package android.net;

public class Uri { public static final Uri EMPTY=new Uri(""); private final String s; private Uri(String s){this.s=s;} public static Uri parse(String s){return new Uri(s);} public String toString(){return s;}
  public String getPath(){int i=s.indexOf("://"); return i<0?s:s.substring(i+3);} public String getScheme(){int i=s.indexOf(':');return i<0?null:s.substring(0,i);} public static String decode(String s){return s;} public boolean equals(Object o){return o instanceof Uri&&((Uri)o).s.equals(s);} public int hashCode(){return s.hashCode();} }
