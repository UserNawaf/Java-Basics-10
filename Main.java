//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Movie mm = new Movie("X",25.8,"Nawaf Al jehani");
        Book b1 = new Book("principal oop",99.9,"Nawaf Al Jehani");


        System.out.println("==============================");
        System.out.println("      Welcome,Product Movie:       ");
        System.out.println(mm);
        System.out.println("Discount : "+mm.getDiscount());
        System.out.println("==============================");
        System.out.println("      Welcome,Product Book       ");
        System.out.println(b1);
        System.out.println("Discount :"+b1.getDiscount());







    }

    }
