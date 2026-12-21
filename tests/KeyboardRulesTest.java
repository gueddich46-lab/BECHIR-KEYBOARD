package com.bechir.keyboard;
import java.util.*;
public class KeyboardRulesTest {
 public static void main(String[] args){
  int l=0;for(String n:new String[]{"AR","FR","EN","AR","FR","EN"}){if(!KeyboardRules.languageName(l).equals(n))throw new AssertionError(n);l=KeyboardRules.nextLanguage(l);}
  Set<Integer> marks=new HashSet<>();
  for(String[] row:KeyboardRules.arabicMarks())for(String m:row){if(!KeyboardRules.isArabicMark(m)||Character.getType(m.codePointAt(0))!=Character.NON_SPACING_MARK||!KeyboardRules.markLabel(m).equals("\u25cc"+m))throw new AssertionError(m);marks.add(m.codePointAt(0));}
  if(!marks.equals(Set.of(0x064b,0x064c,0x064d,0x064e,0x064f,0x0650,0x0651,0x0652)))throw new AssertionError("marks");
  if(!KeyboardRules.keyText("é",true).equals("É")||!KeyboardRules.keyText("œ",true).equals("Œ"))throw new AssertionError("accent");
  if(KeyboardRules.rowHeight(49,800,false)!=49||KeyboardRules.rowHeight(64,800,false)!=64||KeyboardRules.rowHeight(49,360,true)>49)throw new AssertionError("height");
  if(KeyboardRules.isArabicMark("لا")||KeyboardRules.isArabicMark("ض"))throw new AssertionError("false mark");
  System.out.println("Rainbow keyboard rules checks passed");
 }
}
