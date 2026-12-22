package org.house.lcars.fire;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
public class Panel extends Activity {
 public void onCreate(Bundle b){super.onCreate(b); WebView w=new WebView(this); setContentView(w); w.setWebViewClient(new WebViewClient(){public boolean shouldOverrideUrlLoading(WebView v,String u){return true;}}); w.getSettings().setJavaScriptEnabled(true); w.loadUrl("file:///android_asset/index.html");}
}
