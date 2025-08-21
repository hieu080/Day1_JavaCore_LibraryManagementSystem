package com;

import java.util.ArrayList;
import java.util.List;

public class Librarian extends Person implements UserAction{
    private int labrarianId;
    public List<Book> managedBookList;

    public Librarian(){};

    public  Librarian(int age, String name, int labrarianId){
        super(age, name);
        this.labrarianId = labrarianId;
        this.managedBookList = new ArrayList<>();
    }

    @Override
    public void performAction(Book book) {
        managedBookList.add(book);
        System.out.println("Đã thêm sách :" + book.getTitle() + " vào thư viện.");
    }

    @Override
    public String toString() {
        return "Librarian{" +
                "labrarianId=" + labrarianId +
                "name=" + this.getName() +
                "age=" + this.getAge() +
                ", managedBookList=" + managedBookList +
                '}';
    }
}
