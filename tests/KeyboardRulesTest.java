package com.bechir.keyboard;
import java.util.*;
public class KeyboardRulesTest {
 public static void main(String[] args){
  int language=0;
  for(String expected:new String[]{"عربي","FR","EN","عربي","FR","EN"}){
   if(!KeyboardRules.languageName(language).equals(expected))throw new AssertionError(expected);
   language=KeyboardRules.nextLanguage(language);
  }
  for(String key:new String[]{"a","e","i","o","u","c","y"}){
    String[] lower=KeyboardRules.frenchVariants(key,false),upper=KeyboardRules.frenchVariants(key,true);
    if(lower.length==0||!Arrays.equals(upper,Arrays.stream(lower).map(s->s.toUpperCase(Locale.ROOT)).toArray(String[]::new)))throw new AssertionError(key);
  }
  if(KeyboardRules.frenchVariants("b",false).length!=0)throw new AssertionError("unexpected variants");
  if(!KeyboardRules.keyText("é",true).equals("É"))throw new AssertionError("shift");
  if(KeyboardRules.keyHeight(360,true)>46||KeyboardRules.keyHeight(320,true)<30||KeyboardRules.keyHeight(800,false)!=62)throw new AssertionError("height");
  Set<Integer> marks=new HashSet<>();
  for(String[] row:KeyboardRules.arabicMarks())for(String mark:row){
    if(mark.codePointCount(0,mark.length())!=1||Character.getType(mark.codePointAt(0))!=Character.NON_SPACING_MARK||!KeyboardRules.markLabel(mark).equals("\u25cc"+mark))throw new AssertionError("mark");
    marks.add(mark.codePointAt(0));
  }
  if(!marks.equals(Set.of(0x064b,0x064c,0x064d,0x064e,0x064f,0x0650,0x0651,0x0652)))throw new AssertionError("missing marks");
  System.out.println("KeyboardRules: all tests passed");
 }
}
