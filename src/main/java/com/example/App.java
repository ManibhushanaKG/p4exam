package com.example;
import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;
import com.google.common.collect.ImmutableList;
public class App 
{
    public static void main( String[] args )
    {
        ImmutableList<String> fruits=ImmutableList.of("apple","banana","cherry");
        System.out.println(fruits);
        File sourceFile=new File("source.txt");
        File destFile=new File("destination.txt");
        try{
		FileUtils.copyFile(sourceFile,destFile);
		System.out.println("copy successful");
	}
	catch(IOException e){
		System.out.println("error occured while copy"+e.getMessage());
	}
    }
}
