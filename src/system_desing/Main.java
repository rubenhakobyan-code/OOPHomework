package system_desing;

public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("Harry Potter", "J. K. Rowling", 25.5);
        Book book2 = new Book("The Hobbit", "J. R. R. Tolkien", 18.0);
        Book book3 = new Book("1984", "George Orwell", 12.99);
        Book book4 = new Book("The Little Prince", "Antoine de Saint-Exupery", 9.5);
        Book book5 = new Book("Sherlock Holmes", "Arthur Conan Doyle", 15.0);

        Library library1 = new Library("City Library");
        library1.addBook(book1);
        library1.addBook(book2);
        library1.addBook(book3);

        Library library2 = new Library("School Library");
        library2.addBook(book4);
        library2.addBook(book5);
        library2.addBook(book1);

        library1.showBooks();
        library2.showBooks();

        System.out.println();

        Student student1 = new Student("Ani", 1);
        Student student2 = new Student("Davit", 2);
        Student student3 = new Student("Mariam", 3);
        Student student4 = new Student("Aram", 4);
        Student student5 = new Student("Lilit", 5);
        Student student6 = new Student("Narek", 1);

        Course java = new Course("Java", 5);
        Course math = new Course("Math", 5);

        student1.enroll(java);
        student2.enroll(java);
        student3.enroll(java);
        student6.enroll(java);

        student4.enroll(math);
        student5.enroll(math);
        student1.enroll(math);

        java.showStudents();
        math.showStudents();

        System.out.println();

        Employee employee1 = new Employee("Gor", 500000);
        Employee employee2 = new Employee("Ruzanna");
        employee1.printInfo();
        employee2.printInfo();
    }
}
