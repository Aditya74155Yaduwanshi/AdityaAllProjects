package EmployeeAddManuallyFeature;

public class date {

	public static void main(String[] args) {
		String adidate = "1/May/2025";
		System.out.println("adidate is " + adidate);
		String[] parts = adidate.split("/");
		String day = parts[0];
		String month = parts[1];
		String year = parts[2];

		System.out.println(day + "abcd" + month + "abcde" + year);
	}
}
