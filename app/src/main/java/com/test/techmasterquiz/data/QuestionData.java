package com.test.techmasterquiz.data;

import com.test.techmasterquiz.model.Question;
import java.util.ArrayList;
import java.util.Collections;

public class QuestionData {

    public static ArrayList<Question> getJavaQuestions() {
        ArrayList<Question> list = new ArrayList<>();

        list.add(new Question("Who developed Java?","Microsoft","James Gosling","Google","Oracle",2));
        list.add(new Question("Which keyword is used to inherit a class?","extends","implements","inherit","super",1));
        list.add(new Question("Entry point of a Java program?","run()","main()","start()","execute()",2));
        list.add(new Question("Which company owns Java now?","IBM","Oracle","Google","Apple",2));
        list.add(new Question("Java is a...","Database","Programming Language","OS","Browser",2));
        list.add(new Question("JVM stands for?","Java Virtual Machine","Java Variable Method","Joint VM","None",1));
        list.add(new Question("Size of int?","2 bytes","4 bytes","8 bytes","16 bytes",2));
        list.add(new Question("Package for ArrayList?","java.util","java.io","java.lang","java.sql",1));
        list.add(new Question("Which is not OOP?","Inheritance","Encapsulation","Compilation","Polymorphism",3));
        list.add(new Question("String is...","Mutable","Immutable","Numeric","Primitive",2));

        return list;
    }

    public static ArrayList<Question> getAndroidQuestions() {
        ArrayList<Question> list = new ArrayList<>();
        list.add(new Question("Android is based on?","Linux","Windows","macOS","DOS",1));
        list.add(new Question("Android apps are built in?","Android Studio","VS Code","Eclipse only","NetBeans",1));
        list.add(new Question("Activity lifecycle starts with?","onCreate()","onPause()","onStop()","onDestroy()",1));
        list.add(new Question("XML is used for?","Database","Layouts","Networking","Storage",2));
        list.add(new Question("Intent is used for?","Navigation","Animation","Storage","Camera only",1));
        list.add(new Question("APK stands for?","Android Package","App Kit","Android Program","None",1));
        list.add(new Question("Manifest file name?","AndroidManifest.xml","manifest.java","app.xml","config.xml",1));
        list.add(new Question("RecyclerView is used for?","Lists","Audio","Maps","Camera",1));
        list.add(new Question("Toast is?","Short message","Database","Layout","Thread",1));
        list.add(new Question("Gradle is?","Build tool","Database","IDE","Language",1));
        return list;
    }

    public static ArrayList<Question> getDSAQuestions() {
        ArrayList<Question> list = new ArrayList<>();
        list.add(new Question("FIFO follows?","Queue","Stack","Tree","Graph",1));
        list.add(new Question("LIFO follows?","Queue","Stack","Heap","Graph",2));
        list.add(new Question("Binary Search complexity?","O(n)","O(log n)","O(n²)","O(1)",2));
        list.add(new Question("DFS uses?","Queue","Stack","Array","Heap",2));
        list.add(new Question("BFS uses?","Queue","Stack","Tree","Array",1));
        list.add(new Question("Root of tree?","Top node","Leaf","Edge","Child",1));
        list.add(new Question("LinkedList stores?","Nodes","Indexes","Files","Objects only",1));
        list.add(new Question("Merge Sort complexity?","O(n log n)","O(n²)","O(log n)","O(1)",1));
        list.add(new Question("HashMap average search?","O(1)","O(n)","O(log n)","O(n log n)",1));
        list.add(new Question("Graph consists of?","Vertices and Edges","Rows","Columns","Pointers",1));
        return list;
    }

    public static ArrayList<Question> getAptitudeQuestions() {
        ArrayList<Question> list = new ArrayList<>();
        list.add(new Question("25 + 17 = ?","40","41","42","43",3));
        list.add(new Question("12 × 8 = ?","84","96","88","108",2));
        list.add(new Question("Square root of 144?","10","11","12","13",3));
        list.add(new Question("50% of 200?","50","75","100","150",3));
        list.add(new Question("Next: 2,4,8,16,?","18","24","32","34",3));
        list.add(new Question("15 - 9 = ?","5","6","7","8",2));
        list.add(new Question("100/4 = ?","20","25","30","40",2));
        list.add(new Question("Largest number?","19","91","29","39",2));
        list.add(new Question("7 x 7 = ?","48","49","56","57",2));
        list.add(new Question("Odd one out","2","4","6","7",4));
        return list;
    }

    public static ArrayList<Question> getRandomQuestions(){
        ArrayList<Question> all = new ArrayList<>();
        all.addAll(getJavaQuestions());
        all.addAll(getAndroidQuestions());
        all.addAll(getDSAQuestions());
        all.addAll(getAptitudeQuestions());
        Collections.shuffle(all);
        return all;
    }
}
