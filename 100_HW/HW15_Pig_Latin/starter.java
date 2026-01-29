/*
   * Author:Evan Fullerton
   * Date:12/9
   * Collaborator(s):
*/
// import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter sentence");
		String str = sc.nextLine();
		String strr = "";
		
		String VOWEL = "AEIOUaeiou";
		String CONSONANT = "BCDFGHJKLMNPQRSTVWXYZbcdfghjklmnpqrstvwxyz";
		String word = "";
		boolean stopitttt = false;
		
		
		while(!stopitttt){
			if(str.indexOf(" ")==-1){
				stopitttt = true;
				word = str;
			}
			else {
				word = str.substring(0, str.indexOf(" "));
			}
			// consonant & vowel
			if((CONSONANT.indexOf(word.substring(0, 1))!=-1)&&(VOWEL.indexOf(word.substring(1, 2))!=-1)){
				word = word.substring(1) + "-" + word.substring(0, 1) + "ay";
			}
			// 2 consonants
			else if((CONSONANT.indexOf(word.substring(0, 1))!=-1)&&(CONSONANT.indexOf(word.substring(1, 2))!=-1)){
				word = word.substring(2) + "-" + word.substring(0, 2) + "ay";
			}
			// vowel
			else if(VOWEL.indexOf(word.substring(0, 1))!=-1){
				word = word + "-way";
			}
			else{
				System.out.println("Message");
			}
			strr = strr + " " + word;
			str = str.substring(str.indexOf(" ")+1);
		}
		
		System.out.print(strr.substring(1));
		
	}
}
