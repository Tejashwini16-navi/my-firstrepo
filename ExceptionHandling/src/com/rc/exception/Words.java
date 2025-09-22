package com.rc.exception;
import java.util.Scanner;
import java.io.*;
public class Words {
	public static void main(String[] args) throws Exception {
        // Input file
        FileInputStream fin = new FileInputStream("C:\\Users\\DELL\\Desktop\\tmn\\palindrome.txt");
        Scanner sc = new Scanner(fin);

        // Output file
        FileOutputStream fout = new FileOutputStream("C:\\Users\\DELL\\Desktop\\tmn\\palindromecopy.txt");
        PrintWriter pw = new PrintWriter(fout);

        // Read words one by one
        while (sc.hasNext()) {
            String word = sc.next();
            System.out.println(word); // print to console
            pw.println(word);         // write to output file
        }

        pw.flush();
        sc.close();
        fin.close();
        fout.close();
    }
}
