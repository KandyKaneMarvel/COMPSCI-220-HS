package q2.Week10.Pelican52_6;

import java.io.File;
import java.util.Scanner;

import DataStructures.CircularDeque;

public class pelican52_6 {
    public static void main(String[] args) {
        try {
            var input = new Scanner(new File("src\\q2\\Week10\\Pelican52_6\\Marquee.dat"));
            while (input.hasNextLine()) {
                CircularDeque<String> list = new CircularDeque<>();
                int shift = Integer.parseInt(input.nextLine());
                
                String[] tempList = input.nextLine().split("");
                for (var character : tempList) {
                    list.enqueueFront(character);
                }

                for (int x = 0; x < shift; x++) {
                    list.enqueueFront(list.dequeueRear());
                }

                for (var character : list) {
                    System.out.print(character);
                }
                System.out.println();
            }
            input.close();
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
