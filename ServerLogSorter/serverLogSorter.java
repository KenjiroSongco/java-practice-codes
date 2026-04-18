import java.io.*;

public class serverLogSorter{

	public static void main(String[] args) throws IOException {

		File error = new File("errors.txt");
		File system = new File("system_info.txt");
	    
	    try(BufferedReader br = new BufferedReader(new FileReader (args[0]));
	    	PrintWriter ine = new PrintWriter(new FileWriter("errors.txt"));
	    	PrintWriter inl = new PrintWriter(new FileWriter("system_info.txt"));
			){

	    	String str = br.readLine();

	    	while(str != null){
	    		if(str.startsWith("[ERROR]")){
	    			ine.println(str);
	    		}else if(str.startsWith("[INFO]")){
	    			inl.println(str);
	    		}

	    		str = br.readLine();
	    	}
	    }catch(FileNotFoundException fnfe){
	    	System.err.println("[SYSTEM] File was not found!");
	    }
	}
}