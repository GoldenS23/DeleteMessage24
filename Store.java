package com.goldens.deletemessage24;
import android.content.*;import android.database.*;import android.database.sqlite.*;
public class Store extends SQLiteOpenHelper {
 public Store(Context c){super(c,"vault.db",null,1);}
 public void onCreate(SQLiteDatabase d){d.execSQL("CREATE TABLE messages(id INTEGER PRIMARY KEY AUTOINCREMENT, pkg TEXT, sender TEXT, body TEXT, time INTEGER)");}
 public void onUpgrade(SQLiteDatabase d,int o,int n){}
 public synchronized void add(String pkg,String sender,String body,long time){
  if(body==null||body.trim().isEmpty())return;
  SQLiteDatabase d=getWritableDatabase();
  // Avoid rapid duplicate notifications with identical content.
  Cursor c=d.rawQuery("SELECT id FROM messages WHERE pkg=? AND sender=? AND body=? AND time>? LIMIT 1",new String[]{pkg,sender,body,String.valueOf(time-4000)});
  boolean exists=c.moveToFirst();c.close();if(exists)return;
  ContentValues v=new ContentValues();v.put("pkg",pkg);v.put("sender",sender);v.put("body",body);v.put("time",time);d.insert("messages",null,v);
 }
 public synchronized Cursor recent(){getWritableDatabase().execSQL("DELETE FROM messages WHERE time < "+(System.currentTimeMillis()-86400000L));return getReadableDatabase().rawQuery("SELECT pkg,sender,body,time FROM messages ORDER BY time DESC",null);}
 public synchronized void clear(){getWritableDatabase().delete("messages",null,null);}
}
