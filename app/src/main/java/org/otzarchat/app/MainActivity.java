package org.otzarchat.app;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.view.*;
import android.widget.*;
public class MainActivity extends Activity {
 WebView web; boolean isolate=true;
 static final String SCRIPT="(function(){if(window.__otzarTimer)clearInterval(window.__otzarTimer);function run(){let c=document.querySelector('.ai-chat');if(!c||!c.getClientRects().length){let b=document.querySelector('button.ai-chat-tab__open');if(b)b.click();return;}let s=document.getElementById('otzar-app-style');if(!s){s=document.createElement('style');s.id='otzar-app-style';document.head.appendChild(s);}s.textContent='.ai-chat{position:fixed!important;inset:0!important;width:100%!important;height:100%!important;max-width:none!important;max-height:none!important;transform:none!important;margin:0!important;z-index:2147483000!important;border-radius:0!important;}';}run();window.__otzarTimer=setInterval(run,1200);})()";
 @Override public void onCreate(Bundle b){super.onCreate(b); LinearLayout root=new LinearLayout(this);root.setOrientation(1);Button toggle=new Button(this);toggle.setText("הצג אתר / התחברות");root.addView(toggle);web=new WebView(this);root.addView(web,new LinearLayout.LayoutParams(-1,0,1));setContentView(root);WebSettings s=web.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(false);s.setAllowContentAccess(false);CookieManager.getInstance().setAcceptCookie(true);CookieManager.getInstance().setAcceptThirdPartyCookies(web,true);web.setWebChromeClient(new WebChromeClient());web.setWebViewClient(new WebViewClient(){@Override public void onPageFinished(WebView v,String url){if(isolate && url.startsWith("https://tablet.otzar.org/"))v.evaluateJavascript(SCRIPT,null);}});toggle.setOnClickListener(v->{isolate=!isolate;toggle.setText(isolate?"הצג אתר / התחברות":"חזרה לצ׳אט");if(isolate)web.evaluateJavascript(SCRIPT,null);else web.evaluateJavascript("clearInterval(window.__otzarTimer);document.getElementById('otzar-app-style')?.remove();",null);});web.loadUrl("https://tablet.otzar.org/#/");}
 @Override public void onPause(){super.onPause();CookieManager.getInstance().flush();}
 @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
}
