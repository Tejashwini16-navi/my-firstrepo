package com.rc.exception;
import java.io.*;
public class Palindrome {
	  public static void main(String[] args) throws Exception {
	        // Input file
	        FileInputStream fin = new FileInputStream("C:\\Users\\DELL\\Desktop\\tmn\\palindrome.txt");
	        BufferedReader br = new BufferedReader(new InputStreamReader(fin));

	        // Output file
	        FileOutputStream fout = new FileOutputStream("C:\\Users\\DELL\\Desktop\\tmn\\palindromecopy.txt");
	        PrintWriter pw = new PrintWriter(fout);

	        String line;
	        while ((line = br.readLine()) != null) {
	            // Split line into words
	            String[] words = line.split("\\s+");
	            for (String word : words) {
	                if (isPalindrome(word)) {
	                    System.out.println("Palindrome found: " + word);
	                    pw.println(word); // Write palindrome into file
	                }
	            }
	        }

	        pw.flush();
	        br.close();
	        pw.close();
	        fin.close();
	        fout.close();
	    }

	    // Helper method to check palindrome
	    public static boolean isPalindrome(String str) {
	        str = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase(); // clean string
	        int i = 0, j = str.length() - 1;
	        while (i < j) {
	            if (str.charAt(i) != str.charAt(j)) {
	                return false;
	            }
	            i++;
	            j--;
	        }
	        return str.length() > 0;
	    }
}
