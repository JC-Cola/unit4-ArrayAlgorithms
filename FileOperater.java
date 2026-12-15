package unit4-ArrayAlgorithms;
import java.io.*;
import java.util.*;
public class FileOperater {
    private File myFile;
    private Scanner fileReader;

    public ArrayList String getStringData(String filename){
        try {
            myFile = new File(fileName);
            fileReader=new Scanner(myFile);
            ArrayList<String> list = new newArrayList<>();
            while(fileRedaer.hasNextLine()){
                list.add(fileReader.nextLine());
            }
        } catch (Exception e) {
            System.out.println(e.getMessage);
        }
        return list;
    }   
}
