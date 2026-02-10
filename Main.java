package busapp;

import java.io.IOException;

class Main{

    public static void main(String[] args){

        try{

            new Admin().admin();
        }catch(IOException e){ }


    }
}