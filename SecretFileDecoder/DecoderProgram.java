import java.util.*;

public class DecoderProgram{

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

		System.out.println("Enter input filename:");
		String inputFile = in.nextLine();

		System.out.println("Enter output filename:");
		String outputFile = in.nextLine();

		System.out.println("Decoding complete! Total lines: "+ SecretDecoder.processSecretFile(inputFile,outputFile));
	}
}