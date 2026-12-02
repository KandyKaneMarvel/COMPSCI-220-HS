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

                tempList = new String[list.size()];
                int count = 0;
                for (String character : list) {
                    tempList[count++] = character;
                }

                for (int x = tempList.length - 1; x >= 0; x--) {
                    System.out.print(tempList[x]);
                }
                System.out.println();
            }
            input.close();
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
/*
.85  VIGN 14.82  MOT 26.27  JDSU 1.95  PAGE .94  MCLL .32  DELL 29
 IBM 12.66  COK 11.86  AL 22.00  VSSL 22.80  CCC 18.22 
P 23.27  CSCO 19.86  ZW 12.75  BTDF 22.96  UUJ 11.01  H
*/