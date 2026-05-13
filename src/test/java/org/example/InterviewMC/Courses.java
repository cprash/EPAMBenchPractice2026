package org.example.InterviewMC;


public class Courses {
    private String title;
    private int price;
    private int copies;
    private Details details;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Courses{" +
                "title='" + title + '\'' +
                ", price=" + price +
                ", copies=" + copies +
                ", details=" + details +
                '}';
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getCopies() {
        return copies;
    }

    public void setCopies(int copies) {
        this.copies = copies;
    }

    public Details getDetails() {
        return details;
    }

    public void setDetails(Details details) {
        this.details = details;
    }
}
