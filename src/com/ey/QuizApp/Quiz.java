package com.ey.QuizApp;


import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Quiz {
    Scanner scan= new Scanner(System.in);
    int correctAnswerCount=0;
    int wrongAnswerCount=0;
    public void logic(){
        Questions q1= new Questions("Q1.who introducced java?","A : charles babbage","B: James Gossling","C :Bill gates", "D:None of these");
        Questions q2= new Questions("Q2.What is the Key word used to create  a class","A : class","B: new","C :java", "D:None of these");
        Questions q3= new Questions("Q3.what is access can we you use any where?","A : private ","B: protected","C :Public", "D:None of these");
        Map<Questions, Character> hmap= new HashMap<>();
        hmap.put(q1,'B');
        hmap.put(q2,'A');
        hmap.put(q3,'C');

        for(Map.Entry<Questions, Character> map: hmap.entrySet()){
            System.out.println((map.getKey().getQuestion()));
            System.out.println(map.getKey().getOption1());
            System.out.println(map.getKey().getOption2());
            System.out.println(map.getKey().getOption3());
            System.out.println(map.getKey().getOption4());

            System.out.println("enter your Answer");
            Character ch=scan.next().charAt(0);
            int chans=Character.compare(ch,map.getValue());

            if (chans == 0) {
                System.out.println("Correct");
                correctAnswerCount++;

            }else{
              System.out.println("Wrong");
              wrongAnswerCount++;
            }
        }
        System.out.println();
        System.out.println("Results..........");
        System.out.println("Total no of Questions"+ hmap.size());
        System.out.println("Correct Answers"+" "+correctAnswerCount);
        System.out.println("Wrong Answers "+wrongAnswerCount);
        System.out.println("Percentage Scored "+(correctAnswerCount*100)/hmap.size());
    }


}
