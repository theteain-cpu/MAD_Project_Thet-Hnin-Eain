package my.edu.aiu.mylab4;

import java.time.LocalDate;

public class Book {
   private int id;
   private  String title;
   private double price;
   private boolean isEbook;
   private LocalDate purchasedDate;

   //constructor

    public Book() {
        this.id = 0;
        this.title = "No Title";
        this.price = 0.00;
        this.isEbook = false;
        this.purchasedDate = LocalDate.now();
    }

    //Setters

    public void setId(int id) {this.id = id;}

    public void setTitle(String title) {this.title =title;}

    public void setPrice(double price) {this.price = price;}

    public void setEbook(boolean ebook) {
        isEbook = ebook;
    }

    public void setPurchasedDate(LocalDate purchasedDate) {
        this.purchasedDate = purchasedDate;
    }

    //Getters


    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public boolean isEbook() {
        return isEbook;
    }

    public LocalDate getPurchasedDate() {
        return purchasedDate;
    }
}
