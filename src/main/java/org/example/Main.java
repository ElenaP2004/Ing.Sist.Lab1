package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Animal dog = new Dog();
        Animal cat = new Cat();
        Animal pig = new Pig();
        dog.sound();
        cat.sound();
        pig.sound();
        dog=new Cat();
        dog.sound();

    }}