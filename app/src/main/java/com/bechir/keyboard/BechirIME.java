package com.bechir.keyboard;
import android.inputmethodservice.InputMethodService;import android.content.*;import android.graphics.Color;import android.graphics.Typeface;import android.graphics.drawable.GradientDrawable;import android.view.*;import android.view.inputmethod.*;import android.widget.*;import android.os.Handler;import android.os.Looper;import android.animation.*;import android.content.res.Configuration;
public class BechirIME extends InputMethodService {
 private final Handler handler=new Handler(Looper.getMainLooper());private Runnable repeatDelete;private LinearLayout body;private int lang=0;private boolean shift=false;private boolean symbols=false;
 private final String[][][] letters={{{"ض","ص","ث","ق","ف","غ","ع","ه","خ","ح","ج"},{"ش","س","ي","ب","ل","ا","ت","ن","م","ك","ط"},{"ذ","ء","ؤ","ر","ى","ة","و","ز","ظ","د"}},{{"a","z","e","r","t","y","u","i","o","p"},{"q","s","d","f","g","h","j","k","l","m"},{"w","x","c","v","b","n","é","è"}},{{"q","w","e","r","t","y","u","i","o","p"},{"a","s","d","f","g","h","j","k","l"},{"z","x","c","v","b","n","m"}}};
 public View onCreateInputView(){body=new LinearLayout(this);body.setOrientation(1);int pad=getResources().getConfiguration().orientation==Configuration.ORIENTATION_LANDSCAPE?8:38;body.setPadding(4,9,4,pad);body.setBackgroundColor(0xff100d1c);render();return body;}
 private GradientDrawable bg(int color){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(13*getResources().getDisplayMetrics().density);return d;}
 private void key(LinearLayout row,String s,int weight,Runnable action,boolean special){
 TextView t=new TextView(this);t.setText(s);t.setTextColor(Color.WHITE);t.setTextSize(s.length()>4?14:21);t.setTypeface(null,Typeface.BOLD);t.setGravity(Gravity.CENTER);
 t.setBackground(bg(special?0xff4a2e86:0xff2a243c));
 LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,(int)(KeyboardRules.keyHeight(getResources().getConfiguration().screenHeightDp,getResources().getConfiguration().orientation==Configuration.ORIENTATION_LANDSCAPE)*getResources().getDisplayMetrics().density),weight);p.setMargins(2,3,2,3);row.addView(t,p);
 t.setOnTouchListener((v,event)->{if(event.getAction()==MotionEvent.ACTION_DOWN){t.animate().scaleX(0.91f).scaleY(0.91f).setDuration(70).start();t.setBackground(bg(0xff8653d8));}else if(event.getAction()==MotionEvent.ACTION_UP||event.getAction()==MotionEvent.ACTION_CANCEL){t.animate().scaleX(1f).scaleY(1f).setDuration(120).start();t.setBackground(bg(special?0xff4a2e86:0xff2a243c));}return false;});
 t.setOnClickListener(v->action.run());
 if(s.equals("⌫")){t.setOnLongClickListener(v->{stopRepeat();repeatDelete=new Runnable(){public void run(){if(repeatDelete!=this)return;deleteOne();if(repeatDelete==this)handler.postDelayed(this,85);}};handler.post(repeatDelete);return true;});t.setOnTouchListener((v,e)->{if(e.getAction()==MotionEvent.ACTION_DOWN){t.setBackground(bg(0xff8653d8));t.animate().scaleX(.91f).scaleY(.91f).setDuration(70).start();}if(e.getAction()==MotionEvent.ACTION_UP||e.getAction()==MotionEvent.ACTION_CANCEL){stopRepeat();t.setBackground(bg(0xff4a2e86));t.animate().scaleX(1).scaleY(1).setDuration(100).start();}return false;});}
 }
 private void stopRepeat(){if(repeatDelete!=null){handler.removeCallbacks(repeatDelete);repeatDelete=null;}}
 @Override public void onFinishInputView(boolean finishingInput){stopRepeat();super.onFinishInputView(finishingInput);}
 @Override public void onWindowHidden(){stopRepeat();super.onWindowHidden();}
 @Override public void onDestroy(){stopRepeat();super.onDestroy();}
 private void deleteOne(){InputConnection c=getCurrentInputConnection();if(c!=null){CharSequence selected=c.getSelectedText(0);if(selected!=null&&selected.length()>0)c.commitText("",1);else c.deleteSurroundingTextInCodePoints(1,0);}}
 private void send(String s){InputConnection c=getCurrentInputConnection();if(c!=null)c.commitText(s,1);}
 private void render(){stopRepeat();body.removeAllViews();LinearLayout toolbar=new LinearLayout(this);toolbar.setGravity(Gravity.CENTER_VERTICAL);body.addView(toolbar);key(toolbar,"BECHIR",2,()->{},true);key(toolbar,KeyboardRules.languageName(lang),1,()->{lang=KeyboardRules.nextLanguage(lang);shift=false;symbols=false;render();},true);key(toolbar,symbols?"ABC":"123",1,()->{symbols=!symbols;render();},true);
 if(symbols){String[][] sym={{"1","2","3","4","5","6","7","8","9","0"},{"@","#","$","%","&","-","+","(",")","/"},{"*","\"",":",";","!","?","'","،",".","_"}};if(lang==0)sym[2][5]="؟";else sym[2][7]=",";for(int i=0;i<sym.length;i++){if(i==sym.length-1)lastLetterRow(sym[i]);else row(sym[i]);}}
 else if(lang==0&&shift){renderArabicMarks();}
 else {for(int i=0;i<letters[lang].length;i++){if(i==2)lastLetterRow(letters[lang][i]);else row(letters[lang][i]);}}
 LinearLayout last=new LinearLayout(this);body.addView(last);key(last,lang==0?(shift?"حروف":"تشكيل"):"⇧",1,()->{if(!symbols){shift=!shift;render();}},true);last.getChildAt(0).setEnabled(!symbols);key(last,lang==0?"،":",",1,()->send(lang==0?"،":","),false);key(last,lang==0?"مسافة":"Space",4,()->send(" "),false);key(last,".",1,()->send("."),false);key(last,"↵",1,()->{if(!sendDefaultEditorAction(true))sendDownUpKeyEvents(KeyEvent.KEYCODE_ENTER);},true);}
 private void renderArabicMarks(){
  String[][] marks=KeyboardRules.arabicMarks();
  for(int i=0;i<marks.length;i++){
   LinearLayout row=new LinearLayout(this);body.addView(row);
   for(String mark:marks[i])key(row,KeyboardRules.markLabel(mark),1,()->send(mark),false);
   if(i==marks.length-1)key(row,"⌫",1,()->deleteOne(),true);
  }
 }
 private void lastLetterRow(String[] rr){LinearLayout row=new LinearLayout(this);body.addView(row);for(String k:rr)addLetter(row,k);key(row,"⌫",1,()->deleteOne(),true);}
 private void showVariants(TextView anchor,String[] variants){PopupMenu menu=new PopupMenu(this,anchor);for(String v:variants)menu.getMenu().add(v);menu.setOnMenuItemClickListener(item->{send(item.getTitle().toString());return true;});menu.show();}
 private void row(String[] rr){LinearLayout row=new LinearLayout(this);body.addView(row);for(String s:rr)addLetter(row,s);}
 private void addLetter(LinearLayout row,String s){final String k=KeyboardRules.keyText(s,shift&&!symbols&&lang!=0);key(row,k,1,()->send(k),false);TextView t=(TextView)row.getChildAt(row.getChildCount()-1);
 if(lang==1&&!symbols){final String[] options=KeyboardRules.frenchVariants(s,shift);if(options.length>0)t.setOnLongClickListener(v->{showVariants(t,options);return true;});}
 if(lang==0&&!symbols){String[] variants=null;if(s.equals("ا"))variants=new String[]{"أ","إ","آ","ٱ"};else if(s.equals("و"))variants=new String[]{"ؤ"};else if(s.equals("ي"))variants=new String[]{"ئ","ى"};else if(s.equals("ه"))variants=new String[]{"ة"};else if(s.equals("ء"))variants=new String[]{"ء","أ","إ","آ","ٱ","ؤ","ئ"};if(variants!=null){final String[] options=variants;t.setOnLongClickListener(v->{showVariants(t,options);return true;});}}
 }
}
