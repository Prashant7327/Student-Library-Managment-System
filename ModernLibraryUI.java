import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

// Student Class
class Student {
    String name, id;

    Student(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public String toString() {
        return id + " - " + name;
    }
}

// Book Class
class Book {
    String name, id;
    boolean issued;
    String issuedTo;

    Book(String name, String id) {
        this.name = name;
        this.id = id;
        this.issued = false;
    }

    public String toString() {
        if (issued)
            return id + " - " + name + " (Issued to: " + issuedTo + ")";
        else
            return id + " - " + name + " (Available)";
    }
}

public class ModernLibraryUI extends JFrame implements ActionListener {

    JTextField sName, sId, bName, bId;
    JTextArea output;

    JButton addStudent, addBook, issue, returnBtn, view, clear;

    ArrayList<Student> students = new ArrayList<>();
    ArrayList<Book> books = new ArrayList<>();

    public ModernLibraryUI() {

        setTitle("📚 Library Management System");
        setSize(600, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Dark Theme
        Color bg = new Color(30, 30, 47);
        Color btn = new Color(0, 255, 204);

        getContentPane().setBackground(bg);

        // Input Panel
        JPanel input = new JPanel(new GridLayout(4,2,10,10));
        input.setBackground(bg);

        sName = createField();
        sId = createField();
        bName = createField();
        bId = createField();

        input.add(createLabel("Student Name"));
        input.add(sName);
        input.add(createLabel("Student ID"));
        input.add(sId);
        input.add(createLabel("Book Name"));
        input.add(bName);
        input.add(createLabel("Book ID"));
        input.add(bId);

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(2,3,10,10));
        btnPanel.setBackground(bg);

        addStudent = createButton("Add Student", btn);
        addBook = createButton("Add Book", btn);
        issue = createButton("Issue Book", btn);
        returnBtn = createButton("Return Book", btn);
        view = createButton("View Records", btn);
        clear = createButton("Clear", btn);

        btnPanel.add(addStudent);
        btnPanel.add(addBook);
        btnPanel.add(issue);
        btnPanel.add(returnBtn);
        btnPanel.add(view);
        btnPanel.add(clear);

        // Output
        output = new JTextArea();
        output.setBackground(new Color(44,44,62));
        output.setForeground(Color.WHITE);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scroll = new JScrollPane(output);

        // Layout
        setLayout(new BorderLayout(10,10));
        add(input, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        // Events
        addStudent.addActionListener(this);
        addBook.addActionListener(this);
        issue.addActionListener(this);
        returnBtn.addActionListener(this);
        view.addActionListener(this);
        clear.addActionListener(this);
    }

    // Helper Methods
    JTextField createField() {
        JTextField tf = new JTextField();
        tf.setBackground(new Color(50,50,70));
        tf.setForeground(Color.WHITE);
        return tf;
    }

    JLabel createLabel(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(Color.WHITE);
        return l;
    }

    JButton createButton(String text, Color color) {
        JButton b = new JButton(text);
        b.setBackground(color);
        b.setFocusPainted(false);
        return b;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String studentName = sName.getText();
        String studentId = sId.getText();
        String bookName = bName.getText();
        String bookId = bId.getText();

        if (e.getSource() == addStudent) {
            students.add(new Student(studentName, studentId));
            output.setText("Student Added!");
        }

        if (e.getSource() == addBook) {
            books.add(new Book(bookName, bookId));
            output.setText("Book Added!");
        }

        if (e.getSource() == issue) {
            for (Student s : students) {
                if (s.id.equals(studentId)) {
                    for (Book b : books) {
                        if (b.id.equals(bookId)) {
                            if (!b.issued) {
                                b.issued = true;
                                b.issuedTo = s.name;
                                output.setText("Issued to " + s.name);
                            } else {
                                output.setText("Already Issued!");
                            }
                            return;
                        }
                    }
                }
            }
            output.setText("Student/Book Not Found!");
        }

        if (e.getSource() == returnBtn) {
            for (Book b : books) {
                if (b.id.equals(bookId)) {
                    if (b.issued) {
                        b.issued = false;
                        b.issuedTo = "";
                        output.setText("Book Returned!");
                    } else {
                        output.setText("Already Available!");
                    }
                    return;
                }
            }
            output.setText("Book Not Found!");
        }

        if (e.getSource() == view) {
            output.setText("---- STUDENTS ----\n");
            for (Student s : students)
                output.append(s + "\n");

            output.append("\n---- BOOKS ----\n");
            for (Book b : books)
                output.append(b + "\n");
        }

        if (e.getSource() == clear) {
            sName.setText("");
            sId.setText("");
            bName.setText("");
            bId.setText("");
            output.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ModernLibraryUI().setVisible(true);
        });
    }
}