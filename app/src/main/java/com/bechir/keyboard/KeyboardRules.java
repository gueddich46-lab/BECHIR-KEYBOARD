package com.bechir.keyboard;
import java.util.Locale;
final class KeyboardRules {
    private static final String[] LANGS={"عربي","FR","EN"};
    static int nextLanguage(int lang){return (lang+1)%LANGS.length;}
    static String languageName(int lang){return LANGS[lang];}
    static String keyText(String s,boolean upper){return upper?s.toUpperCase(Locale.ROOT):s;}
    static int keyHeight(int screenHeightDp,boolean landscape){
        if(!landscape)return 62;
        // Five rows and spacing leave room for the editor on shorter screens.
        return Math.max(30,Math.min(46,(screenHeightDp-110)/5));
    }
    static String[][] arabicMarks(){
        return new String[][]{{"َ","ُ","ِ"},{"ً","ٌ","ٍ"},{"ْ","ّ"}};
    }
    static String markLabel(String mark){return "\u25cc"+mark;}
    static String[] frenchVariants(String base,boolean upper){
        String[] a;
        switch(base){
            case "a":a=new String[]{"à","â","ä","æ"};break;
            case "e":a=new String[]{"é","è","ê","ë"};break;
            case "i":a=new String[]{"î","ï"};break;
            case "o":a=new String[]{"ô","ö","œ"};break;
            case "u":a=new String[]{"ù","û","ü"};break;
            case "c":a=new String[]{"ç"};break;
            case "y":a=new String[]{"ÿ"};break;
            default:a=new String[0];
        }
        if(upper)for(int i=0;i<a.length;i++)a[i]=keyText(a[i],true);
        return a;
    }
}
