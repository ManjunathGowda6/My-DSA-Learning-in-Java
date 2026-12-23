
    
    // class pen{//this is th class like a bule print
    //     String color;
    //     String type;//like boll pen, gel pen like that

    //     // to perform function so we want to write the methods 
    //     public void Write() {
    //         System.out.println("writing everything");
    //     }

    // }// the objects comes under the class they are written inside the main function
    // public class OOPs {
    //     public static void main(String[] args) {
    //         pen pen1=new pen();
    //         pen1.color="bule";
    //         pen1.type="gel";

    //         //call the method or the function
    //         pen1.Write();
    //     }
    // }


    // // now to print the color and the type 
    // class Pen{//this is th class like a bule print
    //     String color;
    //     String type;//like boll pen, gel pen like that

    //     // to perform function so we want to write the methods 
    //     public void Write() {
    //         System.out.println("writing everything");
    //     }
    //     public void Pcolor(){
    //         System.out.println(this.color);//this is a key words in the java that helps to 
    //         //which ever the object call the print the color it will print that
    //     }

    // }// the objects comes under the class they are written inside the main function
    // public class OOPs {
    //     public static void main(String[] args) {
    //         Pen pen1=new Pen();
    //         pen1.color="bule";
    //         pen1.type="gel";

    //         //call the method or the function
    //         pen1.Write();

    //         //another object
    //         Pen pen2=new Pen();
    //         pen2.color="black";
    //         pen2.type="ballpen";

    //         pen1.Pcolor();
    //         pen2.Pcolor();
    //     }
    // }



    // //another example student
    // class Student{
    //     String name;
    //     int age;
    //     float marks;

    //     public void Pinfo(){//if anything not defined also put () this brakets
    //         System.out.println("Name: "+this.name);
    //         System.out.println("Age: "+this.age);
    //         System.out.println("Marks: "+this.marks);
    //     }
    //     //for the constractor 1.
    //     Student(){//here the inside the praket retuen called as parameters like (string s,int a)like this 
    //         System.out.println("this was the first constructor");
    //     }
    // }
    // public class OOPs {
    
    //     public static void main(String[] args) {
    //         Student s1=new Student();
    //         // Student s2=new Student();
    //         s1.name="Manjunath";
    //         // s2.name="nisu_akka";
    //         s1.age=21;
    //         // s2.age=26;
    //         s1.marks=8.61f;
    //         // s2.marks=9.5f;

    //         //call the method retun in the class
    //         s1.Pinfo();
    //         // s2.Pinfo();

    //     }
    // }



    // //here the secound type of constractor
    // class Student{
    //     String name;
    //     int age;
    //     float marks;

    //     public void Pinfo(){//if anything not defined also put () this brakets
    //         System.out.println("Name: "+this.name);
    //         System.out.println("Age: "+this.age);
    //         System.out.println("Marks: "+this.marks);
    //     }
    //     //for the constractor 1.
    //     Student(String name,int age,float marks){//here the inside the praket retuen called as parameters like (string s,int a)like this 
    //         this.name=name;//here the first name is the class name secound is the upper line ka name 
    //         this.age=age;
    //         this.marks=marks;
    //     }
    // }
    // public class OOPs {
    
    //     public static void main(String[] args) {
    //         Student s1=new Student("Manjunath",21,8.63f);
            

    //         //call the method retun in the class
    //         s1.Pinfo();
    //         // s2.Pinfo();

    //     }
    // }



    // //the thrid type it is also known as the copy constractor
    // class Student{
    //     String name;
    //     int age;
    //     float marks;

    //     public void Pinfo(){//if anything not defined also put () this brakets
    //         System.out.println("Name: "+this.name);
    //         System.out.println("Age: "+this.age);
    //         System.out.println("Marks: "+this.marks);
    //     }
    //     Student(Student s2){
    //         this.name=s2.name;
    //         this.age=s2.age;
    //         this.marks=s2.marks;
    //     }
    //     Student(){

    //     }
    // }

    // public class OOPs {
        
    //     public static void main(String[] args) {
    //         Student s1=new Student();
                
    //         s1.name="manu";
    //         s1.age=21;
    //         s1.marks=8.63f;

    //         Student s2=new Student(s1);
    //         s2.Pinfo();
    //     }
    // }

    
    // //polymorphism(compile time polymorphism)
    // class Student{
    //     String name;
    //     int age;

    //     public void Pinfo(String name){
    //         System.out.println(name);
    //     }
    //     public void Pinfo(int age){
    //         System.out.println(age);
    //     }
    //     public void Pinfo(String name,int age){
    //         System.out.println(name+" "+age);
    //     }
        
    // }
    // public class OOPs {
    
    //     public static void main(String[] args) {
    //         Student s1=new Student();
    //         s1.name="karthik";
    //         s1.age=21;

    //         s1.Pinfo(s1.name ,s1.age);
    //     }
    // }



    // //Inheritance 
    // class Shape{
    //     String color;
    // }
    // class Triangle extends Shape{

    // }

    // public class OOPs {
    
    //     public static void main(String[] args) {
    //         Triangle t1=new Triangle();
    //         t1.color="red";
    //     }
    // }

    // //single-level inheritance
    // class Shape{
    //     public void Area(){
    //         System.out.println("display the area");
    //     }
    // }
    // class Triangle extends Shape{
    //     public void area(int l,int h){
    //         System.out.println(1/2*l*h);
    //     }
    // }

    // public class OOPs {
    
    //     public static void main(String[] args) {
                       
    //     }
    // } 


    // //muilti-level inheritance
    // class Shape{
    //     public void Area(){
    //         System.out.println("display the area");
    //     }
    // }
    // class Triangle extends Shape{
    //     public void area(int l,int h){
    //         System.out.println(1/2*l*h);
    //     }
    // }
    // class EqTraiangle extends Triangle{
    //     public void area(int l,int h){
    //         System.out.println(1/2*l*h);
    //     }
    // }

    // public class OOPs {
    
    //     public static void main(String[] args) {
                       
    //     }
    // }

    // //Hierarchial-level inheritance
    // class Shape{
    //     public void Area(){
    //         System.out.println("display the area");
    //     }
    // }
    // class Triangle extends Shape{
    //     public void area(int l,int h){
    //         System.out.println(1/2*l*h);
    //     }
    // }
    // class Circle extends Shape{
    //     public void area(int r){
    //         System.out.println((3.14)*r*r);
    //     }
    // }

    // public class OOPs {
    
    //     public static void main(String[] args) {
                       
    //     }
    // }


    // //for the abstarction
    // abstract class Animal{
    //     abstract void walk();
    //     Animal(){
    //         System.out.println("contractor can be done");
    //         //the o/p is :contractor can be done
    //         //here also done
    //     }
    // }

    // class horse extends Animal{
    //     horse(){
    //         System.out.println("here also done");
    //     }
    //     public void walk(){
    //         System.out.println("walk using 4legs");
    //     }
    // }
    // class chicken extends Animal{
    //     public void walk(){
    //         System.out.println("walk in 2 legs");
    //     }
    // }
    // public class OOPs {
    
    //     public static void main(String[] args) {
    //         horse h1=new horse();
    //         // h1.walk();

    //         // // for another question ex tio run time error 
    //         // Animal a1=new Animal();//this is called as  the run time error 
    //         // a1.walk();

    //     }
    // }


    //interfaces is that another part of the abstraction and also multi interface like 2 base class and one devi
    interface Animal{
        void walk();
    }
    interface Brids{
        void fly();
    }
    class Egale implements Animal,Brids{
        public void walk(){
            System.out.println("can walk");
        }
        public void fly(){
            System.out.println("can fly");
        }
    }
    public class OOPs {
    
        public static void main(String[] args) {
            Egale e1=new Egale();
            e1.walk();
            e1.fly();
        }
    }

    