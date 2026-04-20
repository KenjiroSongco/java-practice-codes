import java.io.*;

public class SecretDecoder{

	public static String reverseText(String text){
		String result = "";

		for(int i = text.length()-1;i>=0;i--){
			result += text.charAt(i);
		}

		return result;
	}

	public static String decodeLine(String line){
		String temp = line;
		temp = reverseText(temp);

		temp = temp.replace('*',' ');

		return temp;
	}

	public static int processSecretFile(String inputFile, String outputFile){
		int linesProcessed = 0;
		File output = new File(outputFile);


		try(
			BufferedReader br = new BufferedReader(new FileReader(inputFile));
			PrintWriter in = new PrintWriter(new FileWriter(output));
		){
			String str=br.readLine();

			while(str != null){
				str = decodeLine(str);
				in.println(str);
				linesProcessed++;
				str=br.readLine();
			}

			if(linesProcessed==0){
				throw new IOException();
			}

		}catch(IOException e){
			System.out.println("Error processing file");
		}

		return linesProcessed;
	}

}