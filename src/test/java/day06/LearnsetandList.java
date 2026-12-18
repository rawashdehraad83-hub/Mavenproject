package day06;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LearnsetandList {

	public static void main(String[] args) {
	/*	String [] name =new String[5];
		name[0]="Ahmad";
		name[1]="Mohammad";
		name[2]="Ali";
		name[3]="Noha";
		name[4]="Israa";
		Arrays.sort(name);
		System.out.println(name);
		for(int i=0;i<name.length;i++) {
			
			System.out.println(name[i]);
			
		

	}
	//int []arr= {0,10,1000,100};	
		
		List <String> Is =new ArrayList <String>();
		Is.add("Ahmad");
		Is.add("Raad");
		Is.add("Ghadeer");
		Is.remove("Ahmad");
		System.out.println(Is.contains(("Ghadeer")));
		
		for(String e:Is) {
			System.out.println(e);
		}
		Collections.sort(Is);
		Is.get(1);
		Is.size();
		System.out.println(Is.get(1));
		System.out.println(Is.size());
	System.out.println();*/
		
		//set
		Set<Integer> num=new HashSet<Integer>();
		num.add(987);
		num.add(9);
		num.add(200);
		num.add(231);
		for(int w:num) {
			System.out.println(w);
			
		}
		
		List<Integer> num2=new ArrayList<Integer>(num);
		System.out.println(num2.get(1));
	}

}
