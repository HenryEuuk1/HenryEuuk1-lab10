import java.util.regex.*;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.util.Scanner;
public class WordCounter {
    public static int processText(StringBuffer text, String stopword)
    throws TooSmallText,InvalidStopwordException{
        Pattern regex = Pattern.compile("[A-Za-z]+");
        Matcher regexMatcher = regex.matcher(text.toString());
        int count = 0;
        int find = 0;
        boolean hasStopword =  false;
        while (regexMatcher.find()) {
            count++;
        String a = regexMatcher.group();
                if(stopword != null && a.equals(stopword)&& find == 0){
                    hasStopword = true;
                    find = count;
                }
                
                
            }
        if(count < 5) {
            throw new TooSmallText("Only found " + count + " words.");
        }
        if(stopword == null){
            return count;
        }
        if(find != 0) return find;
        if(!hasStopword){
            throw new InvalidStopwordException("Couldn't find stopword: "+ stopword);
        }
        return count;
    }
    public static StringBuffer processFile(String path)throws EmptyFileException,IOException{
        try(LineNumberReader reader = new LineNumberReader(new InputStreamReader(new FileInputStream(path)))){
            String line = reader.readLine();
            StringBuffer a = new StringBuffer();
                while(line != null){ 
                a.append(line); 
                line = reader.readLine();
                }
                if(a.length() == 0){
                    throw new EmptyFileException(path + " was empty");
                }
                return a;
        } catch (FileNotFoundException e){
           BufferedReader b = new BufferedReader(new InputStreamReader(System.in));
           return processFile(b.readLine());
            
        }catch (IOException e){
            throw e;
        }
    }
    public static void main(String[] args) throws IOException{ 
        int input = 0;
        BufferedReader a = new BufferedReader(new InputStreamReader(System.in));
        while(input != 1 && input != 2){
            System.out.println("Use File(Number 1) or Text(Number 2):");
            try{ 
                input = Integer.parseInt(a.readLine());
            } catch (Exception e){
            }
        }
        String firstline = args[0];
        String stopword;
        StringBuffer  b = new StringBuffer();
        if(args.length > 1){
            stopword  = args[1];
        }else{
            stopword = null;
        }
            if(input == 1){
                try{
                    b = processFile(firstline);
                } catch(EmptyFileException e) {
                    System.out.println(e);
                    b = new StringBuffer("");
                }
            }else{
                b = new StringBuffer(firstline);
            }
            try{
                System.out.println("Found " + processText(b, stopword) + " words.");
            } catch (TooSmallText e){
                System.out.println(e);
            }catch (InvalidStopwordException e){
                System.out.println(e);
                System.out.print("Enter a new stopword:");
                String newStopword = a.readLine();
                try{
                    System.out.println("Found " + processText(b, newStopword) + " words.");
                } catch (Exception e1){
                    System.out.println(e1);
                } 
        }
    }
}

    
