package onlineCourse;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

import entities.Users;

public class Program {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Set<Users> set = new HashSet<>();
		
		System.out.println("How many students for course A? ");
		int n = sc.nextInt();
		
		for (int i = 0; i < n; i++) {
			System.out.print("Number: ");
			int id = sc.nextInt();
			set.add(new Users(id));
		}
		
		System.out.println("How many students for course B? ");
		n = sc.nextInt();
		
		for (int i = 0; i < n; i++) {
			System.out.print("Number: ");
			int id = sc.nextInt();
			set.add(new Users(id));
		}
		
		System.out.println("How many students for course C? ");
		n = sc.nextInt();
		
		for (int i = 0; i < n; i++) {
			System.out.print("Number: ");
			int id = sc.nextInt();
			set.add(new Users(id));
		}
		
		System.out.print("Total students: " + set.size());
		
		
		sc.close();
	}

}
