/*
    Lecture note example - Random!!
*/

class LectureRandom{
    public static void main(String args[]) {
        // Your Code Goes here!
        double max = Math.random()*45+30;
        double min = Math.random()*80+80;
        System.out.print((int)(Math.random()*(max-min)+min));
	}
}
