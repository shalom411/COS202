/*Nzinrit shalom Ezekiel
CIS/CSC/24/053
COMPUTER SCIENCE*/
/*
 * Laboratory 2
 * Task 2.4: Time Conversion
 * Description: This program converts 10,000 seconds
 * into hours, minutes and remaining seconds
 * using division and modulus operators.
 */
public class Time {
    public static void main(String[] args) {
        int totalSeconds = 10000;
        int hours =  totalSeconds / 3600;
        int remainingSeconds = totalSeconds % 3600;
        int minutes = remainingSeconds / 60;
        int seconds = remainingSeconds % 60;
        System.out.println("Hours: " + hours);
        System.out.println("Minutes: " + minutes);
        System.out.println("Seconds: " + seconds);
    }
}
