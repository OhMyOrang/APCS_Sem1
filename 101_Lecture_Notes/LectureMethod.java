/* 
    Lecture note example - Methods
*/
import java.util.Scanner;

class LectureMethod{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.print(calc(a, b));
	}
	
	public static int calc(int a, int b) {
	    if (a<0) {
	        a = -a;
	    }
	    return a;
	}
}