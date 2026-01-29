// Evan Fullerton
// 12/12

import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
		int eightOrMore = 0;
		int specialSymbol = 0;
		int both = 0;
		int none = 0;
		String [] symbols = new String[8];
		symbols[0] = "!";
		symbols[1] = "@";
		symbols[2] = "#";
		symbols[3] = "$";
		symbols[4] = "%";
		symbols[5] = "^";
		symbols[6] = "&";
		symbols[7] = "*";
		    
		
		
        for(int j=0;j<passwords.length;j++){
            // both
            if(passwords[j].length()>=8 && containsSymbol(passwords[j], symbols)){
                both++;
            } 
            // 8 or more
            else if(passwords[j].length()>=8){
                eightOrMore++;
            }
            // special symbol
            else if(containsSymbol(passwords[j], symbols)){
                specialSymbol++;
            }
            else{
                none++;
            }
        }
		System.out.print("8 or more - " + eightOrMore + "\ncontains symbol - " + specialSymbol + "\nboth - " + both + "\nnone - " + none);
	}
	   public static boolean containsSymbol(String password, String[] symbols){
	       for(int i=0;i<symbols.length;i++){
	           if(password.contains(symbols[i])){
	               return true;
	           }
	       }
	       return false;
	   }
}
