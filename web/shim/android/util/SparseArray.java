package android.util;

public class SparseArray<E> { private final java.util.TreeMap<Integer,E> m=new java.util.TreeMap<>(); public SparseArray(){} public SparseArray(int n){}
  public void append(int k,E v){m.put(k,v);} public void put(int k,E v){m.put(k,v);} public E get(int k){return m.get(k);} public E get(int k,E d){E e=m.get(k);return e==null?d:e;} public int size(){return m.size();}
  public E valueAt(int i){for(E e:m.values())if(i--==0)return e;return null;} }
