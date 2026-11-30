package q2.Week10.Pelican52_6;

import java.io.File;
import java.util.Scanner;

import DataStructures.CircularDeque;

public class pelican52_6 {
    public static class unit implements Comparable<unit>{
        double price = 0;
        String name = "";

        public unit(String n, double p) {
            this.price = p;
            this.name = n;
        }

        public double getPrice() {
            return this.price;
        }

        public String getName() {
            return this.name;
        }

        public String toString() {
            return this.name + " " + this.price;
        }

        public int compareTo(unit a) {
            return (int)(this.price - a.getPrice());
        }
    }
    public static void main(String[] args) {
        try {
            var input = new Scanner(new File("Marquee.dat"));
            while (input.hasNext()) {
                CircularDeque<unit> list = new CircularDeque<>();

                
            }
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
