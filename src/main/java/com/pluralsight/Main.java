package com.pluralsight;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String nameAndScore = "Slytherin:Gryffindor|23:59";
        System.out.println(nameAndScore);

        String[] nameAndScoreParts = nameAndScore.split("\\|");

        String nameCode = nameAndScoreParts[0];
        String scoreCode = nameAndScoreParts[1];
        System.out.println(nameCode);
        System.out.println(scoreCode);

        String[] names = nameCode.split("\\:");
        String name1 = names[0];
        String name2 = names[1];

        String[] scores = scoreCode.split("\\:");
        int score1 = Integer.parseInt(scores[0]);
        int score2 = Integer.parseInt(scores[1]);

        if (score1 == score2) {
            System.out.println("It's a tie");
        } else if (score1 > score2) {
            System.out.println(name1 + "wins");
        } else {
            System.out.println(name2 + "wins");
        }


    }
}