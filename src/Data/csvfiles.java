package Data;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class csvfiles {

	public static void main(String[] args) throws IOException {
		

		String csvfiles = System.getProperty("user.dir")+"//Data//marks.csv";
		FileWriter writer = new FileWriter(csvfiles);

		writer.append("S101, Tej, Java, 72\n");
		writer.append("S101, Mahesh, DBMS,  69 \n");
		writer.append("S102, Anjali, Java,  93\n");
		writer.append("S102, Kiran, DBMS,  80\n");
		

		writer.close();
		System.out.print("Csv file is created at"+ csvfiles);
		
	}

}










