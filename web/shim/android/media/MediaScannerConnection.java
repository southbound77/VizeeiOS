package android.media;

public class MediaScannerConnection { public interface OnScanCompletedListener{void onScanCompleted(String s,android.net.Uri u);} public static void scanFile(android.content.Context c,String[] a,String[] b,OnScanCompletedListener l){} }
