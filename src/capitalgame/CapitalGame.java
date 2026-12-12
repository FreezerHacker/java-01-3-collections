package capitalgame;

import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.List;
import java.io.FileWriter;


public class CapitalGame {

    String archive = "countries.txt";
    Integer points = 0;
    String name = "";
    private final Map <String, String> countrymapsnew = new HashMap<>();



    public void loadCountries() {



        try (BufferedReader breader = new BufferedReader(new FileReader(archive))) {

            String line = "";

            while ((line = breader.readLine()) != null) {
                line = line.trim();
                String [] parts = line.split(" ", 2);
                if (parts.length == 2) {

                    String country = parts[0].trim();
                    String city = parts[1].trim();
                    countrymapsnew.put(country, city);

                }





            }



        } catch(IOException e){

            System.out.println("Error al leer el archivo "+ archive);


        }

    }


    public void play() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name");
        name = scanner.nextLine();
        List<String> countrylistaleatory = new ArrayList<>(countrymapsnew.keySet());
        Collections.shuffle(countrylistaleatory);

        for (int i = 0; i < 10; i++) {
            String country = countrylistaleatory.get(i);
            System.out.println("What is the capital of " + country + "?");

            String answer = scanner.nextLine();
            String capital = countrymapsnew.get(country);

            if (answer.equalsIgnoreCase(capital)) {
                points++;
                System.out.println("Correct!");
            } else {
                System.out.println("Wrong! It was " + capital);
            }
        }

        System.out.println("The total points is "+ points);
        saveScore();

    }


    public void saveScore() {

        try (FileWriter writer = new FileWriter("classificacio.txt", true)) {

            writer.write(name + " " + points + "\n");

        } catch(IOException e){

            System.out.println("Error al escribir el archivo classificacio.txt");

        }

    }




}