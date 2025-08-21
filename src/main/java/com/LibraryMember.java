package com;

import java.util.ArrayList;
import java.util.List;

public class LibraryMember extends Person implements UserAction {
    private int memberId;
    private List<Book> borrowedBookList;

    public LibraryMember(){};

    public  LibraryMember(int age, String name, int memberId) {
        super(age, name);
        this.memberId = memberId;
        this.borrowedBookList = new ArrayList<>();
    }

    @Override
    public void performAction(Book book) {
        if(book.isAvailable()){
            borrowedBookList.add(book);
            book.setAvailable(false);
            System.out.println("Đã mượn sách :" + book.getTitle());
        }else {
            System.err.println("Sách " + book.getTitle() + " không có sẵn.");
        }
    }

    @Override
    public String toString() {
        return "LibraryMember{" +
                "memberId=" + memberId +
                "name=" + this.getName() +
                "age=" + this.getAge() +
                ", borrowedBookList=" + borrowedBookList +
                '}';
    }
}
