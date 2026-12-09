package com.smartinn.mockito.singleton;


import java.util.*;

public class AnagramApp {

    boolean anagramSort(String s1,String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        char[] a1=s1.toCharArray();
        char[] a2=s2.toCharArray();
        Arrays.sort(a1);
        Arrays.sort(a2);

        if(!Arrays.equals(a1,a2)){
            return false;
        }

        return true;
    }

    boolean anagram(String s1,String s2){
        if (s1.length()!=s2.length()){
            return false;
        }

        int[] arr=new int[256];


        for (int i = 0; i < s1.length(); i++) {
         arr[s1.charAt(i)]++;
         arr[s2.charAt(i)]--;
        }

        for (int a:arr){
            if (a!=0){
                return false;
            }
        }

        return true;
    }


    public Map<String, Long> anagramSentence(String s){
        List<String> orderedList=new ArrayList<>();
        List<String> list=Arrays.asList(s.split(" "));
        for (String l:list){
            char[] x=l.toCharArray();
            Arrays.sort(x);
            orderedList.add(String.valueOf(x));
        }

        Map<String,Long> map=new HashMap<>();
        for (String l:orderedList){
            map.merge(l,1l, (a,b)->a+1);
        }

        return map;

    }

    public static void main(String[] args) throws InterruptedException {
        AnagramApp app=new AnagramApp();
        System.out.println(app.anagram("ali","ial"));
        System.out.println(app.anagramSentence("listen silent hello enlist world olleh"));
    }
}
