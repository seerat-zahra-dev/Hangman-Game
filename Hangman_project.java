/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hangman_project;

import java.io.*;
import java.util.*;

/**
 *
 * @author Microsoft
 */
public class Hangman_project {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input =new  Scanner (System.in);
        int choice =0;
        do{
            try{
        System.out.println("=====================================\n             HANGMAN GAME            ");
        System.out.println("1.Start The Game ");
        System.out.println("2.Exit ");
        System.out.println("=====================================");
        
        System.out.println("\n\nEnter choice: ");
        choice =input.nextInt();
        if(choice==2){
        System.out.println("Game closed");
        }
        else{
        
        switch(choice){
            case 1:
            {
                  Start_Game();
                  break;
            }
            default:
            {
                  System.out.println("Invalid Choice!!! Please Enter 1 to Start AND 2 to Exit");
                  break;
            }
        }
        }
            }
            catch(InputMismatchException r)
            {
            System.out.println("Invalid Input!!! Eneter A Number");
            input.nextLine();
            }
        }while(choice!=2);
    }
    public static void Start_Game()
    {
    Scanner input = new Scanner(System.in);
    String[]words=new String[10];
    String[]hints=new String[10];
    int lives=5;
    try{
    
    Scanner r=new Scanner(new File("Words.txt"));
    Scanner r1= new Scanner(new File("Hints.txt"));
    while(r.hasNextLine()){
        for(int i =0;i<10;i++)
        {
        words[i]=r.nextLine();
        }     
    }
       r.close();
       
    while(r1.hasNextLine()){
        for(int i =0;i<10;i++)
        {
        hints[i]=r1.nextLine();
        }     
    }
   
       r1.close();
       int index =(int)(Math.random() *10);
       String Secret_word=words[index];
       String Hints=hints[index];  
       String []Guessing=new String[Secret_word.length()];
         for(int i=0;i<Secret_word.length();i++){
         Guessing[i]="__";         
         }
         for(int i=0;i<Secret_word.length();i++){
         System.out.print(Guessing[i]+" ");       
         }
          System.out.println("Hint: "+Hints);
          int correct=0;
          do{
         System.out.println("\nEnter the Position for Letter: ");
         int position=input.nextInt();
         input.nextLine();
         System.out.println("Enter Letter: ");
         String letter=input.nextLine();
         
         
         if(Character.toLowerCase(Secret_word.charAt(position-1))==Character.toLowerCase(letter.charAt(0))){
           Guessing[position-1]=letter;
           System.out.println("CORRECT GUESS");
           correct++;
        
    }
         else{
         System.out.println("INCORRECT GUESS");
         lives--;
         System.out.println("Lives Remaining: "+lives);
         }
          for(int i=0;i<Secret_word.length();i++){
         System.out.print(Guessing[i]+" ");     
        
         }
          System.out.println("Lives Remaining: "+lives);
          }
          
          while(lives>0&&correct<Secret_word.length());
          if(correct==Secret_word.length()){
           System.out.println("CONGRATS!! YOU GUESSED THE WORD");
            System.out.println("Hiddden Word: "+Secret_word);
           System.out.println("Game Endded");
          }
          else{
          System.out.println("YOU LOST!! Game Ended");
          System.out.println("Hidden Word: "+Secret_word);
          }
          
    } 
    
    catch(IOException r){
    System.out.println("Error!! "+r.getMessage());
    }
    catch(InputMismatchException r)
    {
            System.out.println("Invalid Input!!! Eneter A Number");
            input.nextLine();
    }
    }
    
}
