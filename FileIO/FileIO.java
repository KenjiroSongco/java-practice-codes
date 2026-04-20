import java.io.*;
import java.util.Arrays;

public class FileIO{
	public static void main(String[] args) throws IOException{
		File myFile = new File("output.txt");
		System.out.println("output.txt created!");

	   try(BufferedReader br = new BufferedReader(new FileReader("input.txt"));
	   		PrintWriter out = new PrintWriter(new FileWriter(myFile));	
		){
	  

	   	String[] array = new String[10];
	 	int ctr=0;

	   	String str=br.readLine();

	   	for(int i=0;str != null && i<array.length; i++){
	   			array[i]=str;
	   			str=br.readLine();
	   	}

	 	for(int i=0;i<array.length;i++){
	 		if(array[i] != null){

	 			String[] parts = array[i].split(",");
	 			int updatedAge = Integer.parseInt(parts[1].trim())+1;

	 			//override with the new information
	 			array[i] = parts[0] + ", " + updatedAge;
	 			ctr++;
	 		}
	 	}

	 	if(ctr==0){
	 		throw new IOException();
	 	}

	 	for(int i=0;i<array.length;i++){
	 		if(array[i] != null){
				out.println(array[i]);
			}
	 	}

	 	System.out.println("output.txt updated!");

		


		}catch(FileNotFoundException fnfe){
			System.err.println("File not found in the directory!");
		}catch(IOException ioe){
			System.err.println("No data from file!");
		}
	}
}
/*
>File Reader Object
>String array
>Assign values

>extract int value
>>parse int
>iterate by 1

	BufferedInputStream bis = new BufferedInputStream(new FileInputStream("sample input file"));
	BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("sample output file"));


*/