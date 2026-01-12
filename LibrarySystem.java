import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class LibrarySystem {
public static void main(String[] args) {
    new LibraryGUI();
    }
}
class Book{
    private int id;
    private String title;
    private String author;
    private boolean isAvailable;
public Book(int id, String title, String author){
    this.id = id;
    this.title = title;
    this.author = author;
    this.isAvailable = true;
  }
public int getId(){
    return id;
  }
public boolean isAvailable(){
    return isAvailable;
  }
public void issueBook(){
    isAvailable = false;
  }
public void returnBook(){
    isAvailable = true;
  }
public String toString(){
    String status;
  if (isAvailable)
    status = "Available";
  else
    status = "Issued";
return id + " | " + title + " | " + author + " | " + status;
    }
}
class Borrower{
    protected String name;
    protected String type;
public Borrower(String name, String type) {
    this.name = name;
    this.type = type;
    }
public String getName(){
    return name;
  }
public String getType(){
    return type;
  }
public String toString(){
    return name + " | " + type;
  }
}
class Student extends Borrower{
    private String rollNumber;
public Student(String name, String rollNumber){
    super(name, "Student");
    this.rollNumber = rollNumber;
  }
public String getRollNumber(){
    return rollNumber;
  }
public String toString(){
    return name + " | Student | " + rollNumber;
    }
}
class Teacher extends Borrower{
    private String department;
public Teacher(String name, String dept) {
    super(name, "Teacher");
    this.department = department;
  }
public String getDepartment(){
    return department;
  }
public String toString(){
    return name + " | Teacher | " + department;
  }
}
class BorrowRecord{
    Book book;
    Borrower borrower;
public BorrowRecord(Book book, Borrower borrower) {
    this.book = book;
    this.borrower = borrower;
  }
public Book getBook(){
    return book;
  }
public Borrower getBorrower(){
    return borrower;
  }
public String toString(){
    return book + " || Borrowed by: " + borrower;
  }
}
class LibraryManagement{
    ArrayList<Book> books = new ArrayList<Book>();
    ArrayList<BorrowRecord> records = new ArrayList<BorrowRecord>();
    Scanner sc = new Scanner(System.in);
public String viewBooksGUI(){
  if (books.size() == 0)
    return "No books found.";
String result = "";
  for (int i = 0; i < books.size(); i++){
    result = result + books.get(i) + "\n";
   }
    return result;
 }
public String addBookGUI(int id, String title, String author){
  books.add(new Book(id, title, author));
    return "Book added successfully!";
  }
public String issueBookGUI(int id, String name, int type, String info){
  for (int i = 0; i < books.size(); i++) {
   if (books.get(i).getId() == id) {
    if (books.get(i).isAvailable()) {
    Borrower borrower;
    if (type == 1) {
    borrower = new Student(name, info);
 } 
 else {
        borrower = new Teacher(name, info);
   }
    books.get(i).issueBook();
records.add(new BorrowRecord(books.get(i), borrower));
    return "Book issued to " + borrower.getType();
   } 
 else {
      return "Book already issued!";
            }
        }
    }
    return "Book not found!";
}
public String returnBookGUI(int id){
  for (int i = 0; i < books.size(); i++){
   if (books.get(i).getId() == id){
    if (!books.get(i).isAvailable()){
    books.get(i).returnBook();
     return "Book returned!";
}
 else {
        return "Book already available!";
      }
    }
  }
    return "Book not found!";
 }
 public String viewBorrowRecords(){
  if (records.size() == 0)
    return "No books are currently issued.";
    String result = "";
  for (int i = 0; i < records.size(); i++) {
    result = result + records.get(i) + "\n";
    }
    return result;
  }
}
class LibraryGUI extends JFrame implements ActionListener{
LibraryManagement lib = new LibraryManagement();
    JTextArea area = new JTextArea(30, 30);
    JScrollPane scrollPane = new JScrollPane(area);
    JButton viewBtn = new JButton("View");
    JButton addBtn = new JButton("Add");
    JButton issueBtn = new JButton("Issue");
    JButton returnBtn = new JButton("Return");
    JButton viewBorrowRecords = new JButton("Borrow Record");
public LibraryGUI(){
    setTitle("Library Management System");
    setSize(450, 350);
   setLayout(new BorderLayout());
    area.setEditable(false);
   JPanel buttonPanel = new JPanel();
buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
buttonPanel.add(viewBtn);
buttonPanel.add(addBtn);
buttonPanel.add(issueBtn);
buttonPanel.add(returnBtn);
buttonPanel.add(viewBorrowRecords);

area.setEditable(false);
scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

add(scrollPane, BorderLayout.CENTER);
add(buttonPanel, BorderLayout.SOUTH);
    viewBtn.addActionListener(this);
    addBtn.addActionListener(this);
    issueBtn.addActionListener(this);
    returnBtn.addActionListener(this);
    viewBorrowRecords.addActionListener(this);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setVisible(true);
    }
public void actionPerformed(ActionEvent e){
  if (e.getSource() == viewBtn){
    area.setText(lib.viewBooksGUI());
    }
  if (e.getSource() == addBtn){
    int id = Integer.parseInt(JOptionPane.showInputDialog("ID"));
    String title = JOptionPane.showInputDialog("Title");
    String author = JOptionPane.showInputDialog("Author");
    area.setText(lib.addBookGUI(id, title, author));
    }
if (e.getSource() == issueBtn) {
  int id = Integer.parseInt(JOptionPane.showInputDialog("Book ID"));
  String name = JOptionPane.showInputDialog("Borrower Name");
   String[] options = {"Student", "Teacher"};
    int choice = JOptionPane.showOptionDialog(null, "Select Borrower Type", "Borrower",
JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,null, options, options[0]);
  String info;
if (choice == 0){
  info = JOptionPane.showInputDialog("Roll Number");
  area.setText(lib.issueBookGUI(id, name, 1, info));
  }
 else {
  info = JOptionPane.showInputDialog("Department");
  area.setText(lib.issueBookGUI(id, name, 2, info));
        }
    }
if (e.getSource() == viewBorrowRecords){
    area.setText(lib.viewBorrowRecords());
    }
  if (e.getSource() == returnBtn) {
    int id = Integer.parseInt(JOptionPane.showInputDialog("Book ID"));
    area.setText(lib.returnBookGUI(id));
        }
    }
}
