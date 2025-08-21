package com;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Book book1 = new Book(1, "Harry Potter", "John", 2025, true);
        Book book2 = new Book(2, "Stars Night", "Thomas", 2022, true);
        Book book3 = new Book(3, "Dark Knight", "Jane", 2023, true);

        Librarian librarian = new Librarian(25, "Kat", 1);
        librarian.performAction(book1);
        librarian.performAction(book2);
        librarian.performAction(book3);

        LibraryMember libraryMember = new LibraryMember(18, "Kain", 1);
        libraryMember.performAction(book1);
        libraryMember.performAction(book2);
    }
}