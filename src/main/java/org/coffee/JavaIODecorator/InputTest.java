package org.coffee.JavaIODecorator;

import java.io.*;

public class InputTest {

    public static void main(String[] args) throws IOException{
        int c;

        //First we will set up the FileInputStream and decorate it,
        //First with a BufferedInputStream and ten our brand new LowerCaseInputStream filter.

        try{
            InputStream in=new LowerCaseInputStream(new BufferedInputStream(new FileInputStream("/Users/sarthak/Desktop/HeadFirstCodes/Starbuzz/src/main/java/org/coffee/JavaIODecorator/test.txt")));

            while((c=in.read())>=0){
                System.out.print((char)c);
            }
            in.close();

        } catch (IOException e){
            e.printStackTrace();
        }
    }
}
