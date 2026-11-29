package com.goldens.deletemessage24;
import android.service.notification.*;import android.app.Notification;import android.os.Bundle;import java.util.*;
public class MessageListener extends NotificationListenerService {
 private Store store;
 @Override public void onCreate(){super.onCreate();store=new Store(this);}
 @Override public void onNotificationPosted(StatusBarNotification sbn){
  if(sbn==null)return; String p=sbn.getPackageName();
  if(!p.equals("com.whatsapp")&&!p.equals("com.whatsapp.w4b"))return;
  Notification n=sbn.getNotification(); if(n==null)return; Bundle e=n.extras;if(e==null)return;
  CharSequence title=e.getCharSequence(Notification.EXTRA_TITLE);
  CharSequence text=e.getCharSequence(Notification.EXTRA_TEXT);
  CharSequence big=e.getCharSequence(Notification.EXTRA_BIG_TEXT);
  String body=big!=null?big.toString():text!=null?text.toString():"";
  // Messaging-style notification lines may contain several previews.
  CharSequence[] lines=e.getCharSequenceArray(Notification.EXTRA_TEXT_LINES);
  if(lines!=null&&lines.length>0){StringBuilder b=new StringBuilder();for(CharSequence line:lines){if(line!=null)b.append(line).append('\n');}body=b.toString().trim();}
  String sender=title==null?"WhatsApp":title.toString();
  if(body.trim().isEmpty())return;
  store.add(p,sender,body,System.currentTimeMillis());
 }
}
