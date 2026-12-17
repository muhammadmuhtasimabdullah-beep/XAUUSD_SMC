package com.xauusd.smc;
import android.app.*;
import android.os.*;
import android.webkit.*;
import android.graphics.Color;
import android.content.*;
import java.net.*;
import java.io.*;
import org.json.JSONObject;

public class MainActivity extends Activity {
  WebView web;
  static final String CHANNEL="xau_smc_alerts";
  @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(Color.rgb(7,17,31));getWindow().setNavigationBarColor(Color.rgb(7,17,31));
    web=new WebView(this); web.setBackgroundColor(Color.rgb(7,17,31));
    WebSettings s=web.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(true);s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
    web.addJavascriptInterface(new Bridge(),"AndroidBridge");
    web.setWebChromeClient(new WebChromeClient());web.setWebViewClient(new WebViewClient());
    setContentView(web);web.loadUrl("file:///android_asset/index.html"); createChannel();
  }
  class Bridge {
    @JavascriptInterface public String fetchUrl(String url){
      HttpURLConnection c=null;
      try{
        if(!url.startsWith("https://query1.finance.yahoo.com/v8/finance/chart/")) return "{}";
        c=(HttpURLConnection)new URL(url).openConnection();c.setRequestMethod("GET");c.setConnectTimeout(12000);c.setReadTimeout(12000);
        c.setRequestProperty("Accept","application/json");c.setRequestProperty("User-Agent","Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 Chrome/120 Mobile Safari/537.36");
        InputStream in=(c.getResponseCode()<400)?c.getInputStream():c.getErrorStream();ByteArrayOutputStream out=new ByteArrayOutputStream();byte[] buf=new byte[8192];int n;while((n=in.read(buf))>0)out.write(buf,0,n);return out.toString("UTF-8");
      }catch(Exception e){return "{\"error\":\""+e.getMessage().replace("\"","'")+"\"}";}finally{if(c!=null)c.disconnect();}
    }
    @JavascriptInterface public void enableNotifications(){if(Build.VERSION.SDK_INT>=33&&checkSelfPermission("android.permission.POST_NOTIFICATIONS")!=android.content.pm.PackageManager.PERMISSION_GRANTED)runOnUiThread(()->requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"},77));}
    @JavascriptInterface public void notify(String title,String body){runOnUiThread(()->{
      if(Build.VERSION.SDK_INT>=33&&checkSelfPermission("android.permission.POST_NOTIFICATIONS")!=android.content.pm.PackageManager.PERMISSION_GRANTED)return;
      Intent i=new Intent(MainActivity.this,MainActivity.class);PendingIntent pi=PendingIntent.getActivity(MainActivity.this,0,i,PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT);
      Notification.Builder nb=Build.VERSION.SDK_INT>=26?new Notification.Builder(MainActivity.this,CHANNEL):new Notification.Builder(MainActivity.this);
      nb.setContentTitle(title).setContentText(body).setSmallIcon(android.R.drawable.ic_dialog_info).setContentIntent(pi).setAutoCancel(true);
      ((NotificationManager)getSystemService(NOTIFICATION_SERVICE)).notify((int)System.currentTimeMillis(),nb.build());
    });}
  }
  void createChannel(){if(Build.VERSION.SDK_INT>=26){NotificationChannel ch=new NotificationChannel(CHANNEL,"XAUUSD Signals",NotificationManager.IMPORTANCE_DEFAULT);((NotificationManager)getSystemService(NOTIFICATION_SERVICE)).createNotificationChannel(ch);}}
  @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
}