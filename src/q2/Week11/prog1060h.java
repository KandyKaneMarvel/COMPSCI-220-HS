package q2.Week11;

import java.util.Queue;
import java.util.Scanner;
import java.io.File;

public class prog1060h {
    public static class car {
        String carName = "";
        double mileage = 0;

        public car(String cn, double m) {
            carName = cn;
            mileage = m;
        }


    }
    public static void main(String[] args) {
        try {
            var input = new Scanner(new File("Langdat\\invntory.txt"));
            Queue<car>[] list = new Queue[5];

            
            while (input.hasNext()) {
                String type = input.next();
                String carName = type.substring(1);
                type = type.substring(0, 1);

                //I'm gonna start using switches, I dont know why I haven't sooner
                switch (type.toUpperCase()) {
                    case "S":
                        list[0].add(new car(carName, input.nextDouble()));
                        break;
                    case "C":
                        list[1].add(new car(carName, input.nextDouble()));
                        break;
                    case "M":
                        list[2].add(new car(carName, input.nextDouble()));
                        break;
                    case "W":
                        list[3].add(new car(carName, input.nextDouble()));
                        break;
                    case "L":
                        list[4].add(new car(carName, input.nextDouble()));
                        break;
                }

                
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
