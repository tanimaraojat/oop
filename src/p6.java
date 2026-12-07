
class Books {
    int bookId;
    String bookName;
    String author;
    float price;
    String status;

    Books(int bookId, String bookName, String author, float price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
        this.status = "Available";
    }
    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("Status: " + status);
    }
    void inquiry() {
        System.out.println(bookName + " is " + status);
    }
}
class Publisher {
    int id;
    String name;
    String address;
    String phone;
    Publisher(int id, String name, String address, String phone) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phone = phone;
    }

    void display() {
        System.out.println("Publisher: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phone);
    }
}

class User {
    int id;
    String name;
    String address;
    String phone;

    User(int id, String name, String address, String phone) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phone = phone;
    }

    void updateDetails(String address, String phone) {
        this.address = address;
        this.phone = phone;
    }
    void borrowBook(Books book) {
        if (book.status.equals("Available")) {
            book.status = "Borrowed";
            System.out.println(name + " borrowed " + book.bookName);
        } else {
            System.out.println("Book is not available");
        }
    }

    void returnBook(Books book) {
        book.status = "Available";
        System.out.println(name + " returned " + book.bookName);
    }

    void buyBook(Books book) {
        if (book.status.equals("Available")) {
            book.status = "Sold";
            System.out.println(name + " bought " + book.bookName);
        } else {
            System.out.println("Book is not available");
        }
    }
}

class Librarian {
    int id;
    String name;

    Librarian(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void searchBook(Books book) {
        System.out.println("Searching for " + book.bookName);
        book.display();
    }

    void verifyMember(User user) {
        System.out.println("Verified member: " + user.name);
    }

    void orderBook(Books book, Publisher publisher) {
        book.status = "Available";
        System.out.println("Ordered " + book.bookName + " from " + publisher.name);
    }
}

public class p6 {
    public static void main(String[] args) {

        Books book1 = new Books(1, "Java Programming", "James", 500);
        Publisher pub1 = new Publisher(1, "ABC Publications", "Dhaka", "01712345678");
        User user1 = new User(1, "Rahim", "Barishal", "01812345678");
        Librarian librarian1 = new Librarian(1, "Karim");
        book1.display();
        user1.borrowBook(book1);
        book1.inquiry();
        user1.returnBook(book1);
        user1.buyBook(book1);
        librarian1.verifyMember(user1);
        librarian1.searchBook(book1);
        librarian1.orderBook(book1, pub1);

        pub1.display();
    }
}
