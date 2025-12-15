package Data;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class csvmarks {

	public static void main(String[] args) throws IOException {
		

		String csvfiles = System.getProperty("user.dir")+"//data//marks.csv";
		FileWriter writer = new FileWriter(csvfiles);
		
		writer.append("StudentId,Name,Subject,Marks \n");
		
		writer.append("S001,Ravi,English,85");
		writer.append("S001,Ravi,Hindi,85");
		writer.append("S001,Ravi,Maths,85");
		writer.append("S001,Ravi,Sciences,85");
		writer.append("S001,Ravi,History,85");
		writer.append("S002,Priya,English,76");
		writer.append("S002,Priya,Hindi,82");
		writer.append("S002,Priya,Maths,71");
		writer.append("S002,Priya,Sciences,78");
		writer.append("S002,Priya,History,74");
		writer.append("S003,Amit,English,62");
		writer.append("S003,Amit,Hindi,68");
		writer.append("S003,Amit,Maths,59");
		writer.append("S003,Amit,Sciences,65");
		writer.append("S003,Amit,History,60");
		writer.append("S004,Sneha,English,64");
		writer.append("S004,Sneha,Hindi,70");
		writer.append("S004,Sneha,Maths,66");
		writer.append("S004,Sneha,Sciences,62");
		writer.append("S004,Sneha,History,67");
		writer.append("S005,Rahul,English,75");
		writer.append("S005,Rahul,Hindi,80");
		writer.append("S005,Rahul,Maths,72");
		writer.append("S005,Rahul,Sciences,77");
		writer.append("S005,Rahul,History,73");
		writer.append("S006,Neha,English,98");
		writer.append("S006,Neha,Hindi,95");
		writer.append("S006,Neha,Maths,99");
		writer.append("S006,Neha,Sciences,97");
		writer.append("S006,Neha,History,96");
		writer.append("S007,Vikram,English,92");
		writer.append("S007,Vikram,Hindi,89");
		writer.append("S007,Vikram,Maths,94");
		writer.append("S007,Vikram,Sciences,90");
		writer.append("S007,Vikram,History,91");
		writer.append("S008,Anita,English,99");
		writer.append("S008,Anita,Hindi,97");
		writer.append("S008,Anita,Maths,100");
		writer.append("S008,Anita,Sciences,98");
		writer.append("S008,Anita,History,96");
		writer.append("S009,Suresh,English,60");
		writer.append("S009,Suresh,Hindi,64");
		writer.append("S009,Suresh,Maths,58");
		writer.append("S009,Suresh,Sciences,61");
		writer.append("S009,Suresh,History,62");
		writer.append("S010,Meera,English,80");
		writer.append("S010,Meera,Hindi,83");
		writer.append("S010,Meera,Maths,78");
		writer.append("S010,Meera,Sciences,81");
		writer.append("S010,Meera,History,79");
		writer.append("S011,Karan,English,69");
		writer.append("S011,Karan,Hindi,72");
		writer.append("S011,Karan,Maths,67");
		writer.append("S011,Karan,Sciences,70");
		writer.append("S011,Karan,History,68");
		writer.append("S012,Pooja,English,78");
		writer.append("S012,Pooja,Hindi,81");
		writer.append("S012,Pooja,Maths,76");
		writer.append("S012,Pooja,Sciences,79");
		writer.append("S012,Pooja,History,77");
		writer.append("S013,Rohan,English,88");
		writer.append("S013,Rohan,Hindi,85");
		writer.append("S013,Rohan,Maths,90");
		writer.append("S013,Rohan,Sciences,87");
		writer.append("S013,Rohan,History,89");
		writer.append("S014,Divya,English,73");
		writer.append("S014,Divya,Hindi,76");
		writer.append("S014,Divya,Maths,71");
		writer.append("S014,Divya,Sciences,74");
		writer.append("S014,Divya,History,72");
		writer.append("S015,Arjun,English,94");
		writer.append("S015,Arjun,Hindi,91");
		writer.append("S015,Arjun,Maths,96");
		writer.append("S015,Arjun,Sciences,93");
		writer.append("S015,Arjun,History,92");
		writer.append("S016,Kavya,English,82");
		writer.append("S016,Kavya,Hindi,84");
		writer.append("S016,Kavya,Maths,80");
		writer.append("S016,Kavya,Sciences,83");
		writer.append("S016,Kavya,History,81");
		writer.append("S017,Sameer,English,84");
		writer.append("S017,Sameer,Hindi,87");
		writer.append("S017,Sameer,Maths,82");
		writer.append("S017,Sameer,Sciences,85");
		writer.append("S017,Sameer,History,83");
		writer.append("S018,Nisha,English,76");
		writer.append("S018,Nisha,Hindi,79");
		writer.append("S018,Nisha,Maths,74");
		writer.append("S018,Nisha,Sciences,77");
		writer.append("S018,Nisha,History,75");
		writer.append("S019,Vishal,English,67");
		writer.append("S019,Vishal,Hindi,70");
		writer.append("S019,Vishal,Maths,65");
		writer.append("S019,Vishal,Sciences,68");
		writer.append("S019,Vishal,History,66");
		writer.append("S020,Riya,English,63");
		writer.append("S020,Riya,Hindi,67");
		writer.append("S020,Riya,Maths,61");
		writer.append("S020,Riya,Sciences,64");
		writer.append("S020,Riya,History,62");
		writer.append("S021,Aditya,English,80");
		writer.append("S021,Aditya,Hindi,82");
		writer.append("S021,Aditya,Maths,78");
		writer.append("S021,Aditya,Sciences,81");
		writer.append("S021,Aditya,History,79");
		writer.append("S022,Swati,English,76");
		writer.append("S022,Swati,Hindi,78");
		writer.append("S022,Swati,Maths,74");
		writer.append("S022,Swati,Sciences,77");
		writer.append("S022,Swati,History,75");
		writer.append("S023,Manish,English,62");
		writer.append("S023,Manish,Hindi,65");
		writer.append("S023,Manish,Maths,60");
		writer.append("S023,Manish,Sciences,63");
		writer.append("S023,Manish,History,61");
		writer.append("S024,Geeta,English,94");
		writer.append("S024,Geeta,Hindi,92");
		writer.append("S024,Geeta,Maths,95");
		writer.append("S024,Geeta,Sciences,93");
		writer.append("S024,Geeta,History,94");
		writer.append("S025,Ajay,English,71");
		writer.append("S025,Ajay,Hindi,74");
		writer.append("S025,Ajay,Maths,69");
		writer.append("S025,Ajay,Sciences,72");
		writer.append("S025,Ajay,History,70");
		writer.append("S026,Lakshmi,English,87");
		writer.append("S026,Lakshmi,Hindi,89");
		writer.append("S026,Lakshmi,Maths,85");
		writer.append("S026,Lakshmi,Sciences,88");
		writer.append("S026,Lakshmi,History,86");




		writer.close();
		System.out.print("Csv file is created at"+ csvfiles);
		
	}

}
