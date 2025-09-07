import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Project5main {
	public static void main(String[] args) throws IOException {
		
	Scanner scan = new Scanner(System.in);	// Create scanner object for user input.
	
	// Ask user input for source file to read from.
	System.out.print("Please enter your source file: ");
	String source = scan.next();
	File sourceFile = new File(source);
	while(true)	// Check if the user input for a source file exists.
	{
		if(!sourceFile.exists()) {
			System.out.print("This file does not exist.\n");
			System.out.print("Please enter your source file: ");
			source = scan.next();
			sourceFile = new File (source);
		}
		else {
			break;	// If file exists, break the while loop.
		}
	}
	
	// Ask user input for target file to write to.
	System.out.print("Please enter your output file: ");
	String output = scan.next();
	File outputFile = new File (output);
	while(true) {	// Check if the user input for a target file already exists.
		if (outputFile.exists()) {
			System.out.print("This file already exists.\n");
			System.out.print("Please enter your target file: ");
			output = scan.next();
			outputFile = new File (output);
		}
		else {
			break;
		}
	}
	
	// Ask user input for secret key to encrypt or decrypt the source file with.
	System.out.print("Please enter your secret key between -128 and 127: ");
	byte key = scan.nextByte();	
	while (true) {	// Check if the user input for a secret key is between -128 and 127.
		if(key < (byte)-128 || key > (byte)127)	{
			System.out.print("Invalid sercet key please enter a key between -128 and 127: ");
			key = scan.nextByte();
		}
		else {
			break;
		}
	}
	
	/* Create buffered input and output streams that will continuously read a byte, add the key value to encrypt
	 * or decrypt the byte's content, and write to the output file. */
	try(BufferedInputStream input = new BufferedInputStream(new FileInputStream(sourceFile));
	    BufferedOutputStream target = new BufferedOutputStream(new FileOutputStream(outputFile));) {
		int original = 0;
		
		while((original = input.read())!= -1) { 
			target.write((byte)(original + key));
		}
		
		//Display message confirming the encryption or decryption is complete.
		System.out.print(source + " has been copied to " + output + " using the secret key.");
		
		//Close the Scanner.
		scan.close();
		}
	}
}