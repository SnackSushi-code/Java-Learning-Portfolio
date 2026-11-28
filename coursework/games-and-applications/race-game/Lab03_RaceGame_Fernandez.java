/*********************************************************
* Filename: Lab03_RaceGame_Fernandez
* Author: Nicholas Fernandez
* Created: 1/27/2026
* Modified: 1/29/26
* Purpose: Create a racing game that allows multiple racers to compete
* Attributes:
*
* Methods: List of methods: 
*********************************************************/


import java.util.Scanner;
public class Lab03_RaceGame_Fernandez {
    

    private Lab03_Racer_Fernandez[] Racers;

    public void CreateRacers (int NumRacers, Scanner Formula1)
    {
           Racers = new Lab03_Racer_Fernandez[NumRacers];
           
           for (int i = 0; i < Racers.length;i++)
           {
            String RacerName = GetNewRacerName(Formula1);
            Racers[i] = new Lab03_Racer_Fernandez(RacerName);
           }
    }
    
    private String GetNewRacerName (Scanner Formula1)
    {
        System.out.println("Please Enter a name for a Racer:");
        return Formula1.nextLine();
    }

    public void MoveRacers()
    {
        for (int K = 0; K < Racers.length; K++)
        {
            Racers[K].MoveRacer();
        }

    }

    public void DisplayRacers()
    {
        for (int M =0; M < Racers.length; M++)
        {
            System.out.println(Racers[M].toString());
        }
    }

    private boolean CheckRaceOver()
    {
        for (int Vroom = 0; Vroom < Racers.length; Vroom++)
        {
            if (Racers[Vroom].GetDistance() >= 100)
            {
                return true;
            }
        }
    return false;
    }

    public void PlayGame()
    {
        boolean RaceOver = false;
        int LapNumber = 1;

        while (!RaceOver)
        {
            System.out.println("\nLap #" + LapNumber);
            MoveRacers();
            DisplayRacers();
            RaceOver = CheckRaceOver();
            LapNumber++;
        }
    }

public String DetermineWinner()
{
    Lab03_Racer_Fernandez Winner = Racers[0];
    for (int L = 1; L < Racers.length; L++)
    {
        if (Racers[L].GetDistance() > Winner.GetDistance())
        {
            Winner = Racers[L];
        }
    }

    return Winner.GetName();
}







}