package com.lorongtembak.game;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.widget.Toast;
public class MainActivity extends Activity {
 private WebView game;
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  game=new WebView(this);
  WebSettings s=game.getSettings();
  s.setJavaScriptEnabled(true);
  s.setDomStorageEnabled(true);
  s.setAllowFileAccess(true);
  s.setMediaPlaybackRequiresUserGesture(false);
  game.setLayerType(View.LAYER_TYPE_HARDWARE,null);
  setContentView(game);
  game.loadUrl("file:///android_asset/index.html");
  hideBars();
 }
 private void hideBars(){getWindow().getDecorView().setSystemUiVisibility(5894|1024|512);}
 @Override public void onWindowFocusChanged(boolean focus){super.onWindowFocusChanged(focus);if(focus)hideBars();}
 @Override public void onBackPressed(){if(game!=null){game.loadUrl("file:///android_asset/index.html");Toast.makeText(this,"Kembali ke menu game",Toast.LENGTH_SHORT).show();}else super.onBackPressed();}
 @Override protected void onDestroy(){if(game!=null)game.destroy();super.onDestroy();}
}