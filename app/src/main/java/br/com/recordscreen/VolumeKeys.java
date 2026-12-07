package br.com.recordscreen;
import android.accessibilityservice.AccessibilityService;import android.view.KeyEvent;import android.view.accessibility.AccessibilityEvent;import android.content.Intent;
public class VolumeKeys extends AccessibilityService{
 static volatile boolean connected=false; boolean up,down;
 @Override protected void onServiceConnected(){connected=true;}
 @Override public void onAccessibilityEvent(AccessibilityEvent e){}
 @Override public void onInterrupt(){}
 @Override public void onDestroy(){connected=false;super.onDestroy();}
 @Override protected boolean onKeyEvent(KeyEvent e){int k=e.getKeyCode();if(k!=KeyEvent.KEYCODE_VOLUME_UP&&k!=KeyEvent.KEYCODE_VOLUME_DOWN)return false;
 if(e.getAction()==KeyEvent.ACTION_UP){boolean used=k==KeyEvent.KEYCODE_VOLUME_UP?up:down;if(k==KeyEvent.KEYCODE_VOLUME_UP)up=false;else down=false;return used;}
 if(!getSharedPreferences("settings",0).getBoolean("consent",false)||!Bubble.armed||!getSharedPreferences("settings",0).getBoolean("volumeKeys",false))return false;
 if(e.getAction()!=KeyEvent.ACTION_DOWN)return false;if(e.getRepeatCount()==0){if(k==KeyEvent.KEYCODE_VOLUME_UP){up=true;if(!Recorder.busy)startActivity(new Intent(this,MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TOP).putExtra("record",true));}else{down=true;if(Recorder.busy)stopService(new Intent(this,Recorder.class));}}return true;}
}