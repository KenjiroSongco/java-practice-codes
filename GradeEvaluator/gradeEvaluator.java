import java.io.*;

public class gradeEvaluator{

	public static void main(String[] args) throws IOException {
	    File report = new File("report.txt");
	    String[] data = new String[10];
	    int ctr=0;

	    try(BufferedReader br = new BufferedReader(new FileReader(args[0]));
	    	PrintWriter in = new PrintWriter(new FileWriter("report.txt"));
	    ){
	    	
	    	String str = br.readLine();

	    	//move the file contents to the String array

	    	for(int i=0;i<data.length;i++){
	    		if(str != null){
	    			data[i]=str;
	    			str = br.readLine();
	    			ctr++;
	    		}
	    	}

	    	if(ctr==0){
	    		throw new IOException();
	    	}

	    	//split the string informations

	    	for(int i=0;i<data.length;i++){
	    		double average;
	    		String status;
	    		
	    		if(data[i] != null){
	    			String[] temp = data[i].split(",");

	    			//get the average
	    			average = (Double.parseDouble(temp[1].trim()) + Double.parseDouble(temp[2].trim())) / 2;

	    			//determine the status by average
	    			if(average >= 75){
	    				status = "PASSED";
	    			}else{
	    				status = "FAILED";
	    			}

	    			//update the array into the report
	    			data[i]= temp[0] + " - Average: " + average + " - " + status; 

	    			in.println(data[i]);
	    		}
	    	}
	    }catch(FileNotFoundException fnfe){
	    	System.out.println("File not found!");
	    }catch(IOException ioe){
	    	System.out.println("File is empty!");
	    }
	}
}