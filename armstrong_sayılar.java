import com.sun.jdi.PathSearchingVirtualMachine;

import java.util.Scanner;
public class armstrong_sayılar {
    static void main(String[] args) {

        for (int i = 1; i < 1000; i++) {
            boolean armstrongmi = true;
            double a = (int) Math.log10(i) + 1;
            if (i < 10) {
                armstrongmi = true;
            } else if (Math.pow(i % 10, a) + Math.pow(i % 100 / (10), a) + Math.pow(i / 100, a) == i) {
                armstrongmi = true;

            } else {
                armstrongmi = false;
                continue;
            }
            if (armstrongmi) {
                System.out.println(i);
            }


        }
    }
}