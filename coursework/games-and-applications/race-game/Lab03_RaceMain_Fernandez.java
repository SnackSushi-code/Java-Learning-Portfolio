/*********************************************************
* Filename: Lab03_RaceMain_Fernandez
* Author: Nicholas Fernandez
* Created: 1/27/2026
* Modified:1/29/26
* Purpose: Create a racing game that allows multiple racers to compete
* Attributes:
*
* Methods: List of methods: public static void main(String[] args),
                            boolean,
                            nextInt(),
                            Scanner,
                            Construtors,
                            etc..
*********************************************************/


import java.util.Scanner;
public class Lab03_RaceMain_Fernandez {

    public static void main(String[] args) {
        Scanner Formula1 = new Scanner(System.in);
        Lab03_RaceGame_Fernandez Game = new Lab03_RaceGame_Fernandez();

        System.out.println("How Many Racers Would You Like");
        int NumRacers = Formula1.nextInt();
        Formula1.nextLine();



        if (NumRacers <= 0)
        {
            System.out.println("No Racers Were Created.");
        }
        else 
        {
            Game.CreateRacers(NumRacers, Formula1);
            Game.PlayGame();
            String Winner = Game.DetermineWinner();
            System.out.println("The Winner Is:" + Winner);
        }
  
        Formula1.close();
    }












}
