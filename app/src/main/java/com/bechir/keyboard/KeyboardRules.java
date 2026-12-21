package com.bechir.keyboard;
import java.util.Locale;
final class KeyboardRules {
    private static final String[] LANGS={"AR","FR","EN"};
    static int nextLanguage(int lang){return (lang+1)%LANGS.length;}
    static String languageName(int lang){return LANGS[lang];}
    static String keyText(String s,boolean upper){return upper?s.toUpperCase(Locale.ROOT):s;}
    static int rowHeight(int normal,int screenHeightDp,boolean landscape){
        if(!landscape)return normal;
        return Math.max(27,Math.min(normal,(screenHeightDp-115)/6));
    }
    static String[][] arabicMarks(){
        return new String[][]{{"َ","ُ","ِ"},{"ً","ٌ","ٍ"},{"ْ","ّ"}};
    }
    static String markLabel(String mark){return "\u25cc"+mark;}
    static boolean isArabicMark(String text){return text.length()==1&&text.charAt(0)>=0x064b&&text.charAt(0)<=0x0652;}
}
