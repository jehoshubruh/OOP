package Week7;
import java.util.Scanner;

public class Week7_1 {
    
    public static class book{

        String title, author;
        int pubDate;

        book(String title, String author, int pubDate){

            this.title = title;
            this.author = author;
            this.pubDate = pubDate;

        }

    }

    public static void showInfo(book book1, book book2){

        System.out.print("=== Book #1 ===\n\n"
                        +"Title          : " + book1.title + "\n"
                        +"Author         : " + book1.author + "\n"
                        +"Published Date : " + book1.pubDate + "\n\n"
        );

        System.out.print("=== Book #2 ===\n\n"
                        +"Title          : " + book2.title + "\n"
                        +"Author         : " + book2.author + "\n"
                        +"Published Date : " + book2.pubDate + "\n\n"
        );

    }

    public static void main(String args[]){

        book book1 = new book("How to win a WDC","Max Verstappen",2026);
        book book2 = new book("How to avoid inchidents","Charles Leclerc",2027);

        showInfo(book1, book2);

    }

}
