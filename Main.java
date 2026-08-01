//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args){

        Author andersen = new Author("Hans","Andersen");
        Book fairyTales = new Book("Fairy tales", andersen,2023);

        Author pushkin = new Author("Александр", "Пушкин");
        Book ruslanAndLudmila = new Book("Руслан и Людмила", pushkin, 1820);



        System.out.println("Название:" + fairyTales.getTitle() + ",Автор: " + fairyTales.getAuthor().getFirstName() + " " + fairyTales.getAuthor().getLastName() + ",Год выпуска: " + fairyTales.getPublishingYear());

        System.out.println("Название:" + ruslanAndLudmila.getTitle() + ",Автор:" + ruslanAndLudmila.getAuthor().getFirstName() + " " + ruslanAndLudmila.getAuthor().getLastName() + ",Год выпуска: " + ruslanAndLudmila.getPublishingYear());

        fairyTales.setPublishingYear(2026);



    }
}








