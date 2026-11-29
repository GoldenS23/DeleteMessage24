package com.goldens.deletemessage24;
import android.app.*;import android.os.*;import android.content.*;import android.provider.Settings;import android.view.*;import android.widget.*;import android.database.Cursor;import java.text.*;
public class MainActivity extends Activity {
 Store store; LinearLayout root,list; TextView status;
 int green=0xff25d366, dark=0xff101714;
 public void onCreate(Bundle b){super.onCreate(b);store=new Store(this);build();}
 void build(){
  root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(28,28,28,18);root.setBackgroundColor(dark);
  TextView title=new TextView(this);title.setText("DeleteMessage 24");title.setTextSize(26);title.setTextColor(0xffffffff);title.setTypeface(null,1);root.addView(title);
  TextView sub=new TextView(this);sub.setText("WhatsApp & WhatsApp Business notification vault · 24 hours");sub.setTextColor(0xffb9c9bf);sub.setPadding(0,8,0,18);root.addView(sub);
  Button access=button("Enable notification access");access.setOnClickListener(v->{startActivity(new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS));});root.addView(access);
  Button refresh=button("Refresh captured messages");refresh.setOnClickListener(v->refreshList());root.addView(refresh);
  Button clear=button("Clear vault");clear.setOnClickListener(v->{store.clear();refreshList();});root.addView(clear);
  status=new TextView(this);status.setTextColor(0xffa5e7c1);status.setPadding(0,12,0,12);root.addView(status);
  ScrollView sc=new ScrollView(this);list=new LinearLayout(this);list.setOrientation(LinearLayout.VERTICAL);sc.addView(list);
  root.addView(sc,new LinearLayout.LayoutParams(-1,0,1));setContentView(root);refreshList();
 }
 Button button(String s){Button b=new Button(this);b.setText(s);b.setTextColor(0xffffffff);b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(green));return b;}
 @Override protected void onResume(){super.onResume();refreshList();}
 void refreshList(){
  if(list==null)return;list.removeAllViews();Cursor c=store.recent();int count=0;
  while(c.moveToNext()){count++;String pkg=c.getString(0),sender=c.getString(1),body=c.getString(2);long time=c.getLong(3);
   TextView card=new TextView(this);String app=pkg.endsWith("w4b")?"WhatsApp Business":"WhatsApp";
   card.setText(app+" · "+sender+"\n"+body+"\n"+DateFormat.getDateTimeInstance().format(new java.util.Date(time)));
   card.setTextColor(0xffffffff);card.setTextSize(16);card.setPadding(16,16,16,20);card.setBackgroundColor(0xff202a24);
   LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,0,0,12);list.addView(card,lp);
  }c.close();status.setText(count+" captured notification preview(s). Entries older than 24 hours are automatically removed.");
 }
}
