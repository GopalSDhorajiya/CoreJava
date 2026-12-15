package Exceptionhandling;

import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.File;

class Learn3{
    public static void main(String[] args){
        FileReader fr = null;
        try{
            File file;
            file = new File("CoreJava/Exceptionhandling/file.txt");
            fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            System.out.println(br.readLine());
        }
        catch (IOException e)
        {
            System.out.println(e);
        }
    }
}