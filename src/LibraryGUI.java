import javax.swing.*;
import java.awt.*;

public class LibraryGUI extends JFrame {


    JTextField nameField;
    JTextField rollField;
    JTextField bookField;
    JTextField issueDateField;
    JTextField returnDateField;


    JComboBox<String> categoryBox;


    JRadioButton newEdition;
    JRadioButton oldEdition;



    Color background =
            new Color(235,248,250);

    Color headerColor =
            new Color(0,150,170);

    Color buttonColor =
            new Color(0,130,150);




    public LibraryGUI(){


        setTitle("Library Book Issue System");

        setSize(850,650);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );


        setLayout(null);




        JPanel main =
                new JPanel();


        main.setBackground(background);

        main.setBounds(
                0,0,850,650
        );


        main.setLayout(null);


        add(main);





        JPanel header =
                new JPanel();


        header.setBackground(headerColor);

        header.setBounds(
                0,0,850,90
        );


        main.add(header);





        JLabel title =
                new JLabel(
                        "Library Book Issue System"
                );


        title.setForeground(Color.WHITE);


        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );


        header.add(title);






        JPanel card =
                new JPanel();


        card.setBackground(Color.WHITE);

        card.setLayout(null);


        card.setBounds(
                80,130,680,420
        );


        main.add(card);






        nameField =
                new JTextField();


        rollField =
                new JTextField();


        bookField =
                new JTextField();


        issueDateField =
                new JTextField();


        returnDateField =
                new JTextField();





        addField(card,"Student Name",
                nameField,40);


        addField(card,"Roll Number",
                rollField,90);



        addField(card,"Book Title",
                bookField,140);






        JLabel cat =
                new JLabel("Book Category");


        cat.setBounds(
                60,200,130,30
        );


        card.add(cat);





        String categories[] =
                {
                        "Select Category",
                        "Programming",
                        "AI",
                        "Databases",
                        "Networking"
                };



        categoryBox =
                new JComboBox<>(categories);


        categoryBox.setBounds(
                220,200,250,35
        );


        card.add(categoryBox);







        JLabel type =
                new JLabel("Book Type");


        type.setBounds(
                60,250,130,30
        );


        card.add(type);






        newEdition =
                new JRadioButton("New Edition");


        oldEdition =
                new JRadioButton("Old Edition");



        newEdition.setBounds(
                220,250,120,30
        );


        oldEdition.setBounds(
                360,250,120,30
        );


        card.add(newEdition);

        card.add(oldEdition);




        ButtonGroup group =
                new ButtonGroup();


        group.add(newEdition);

        group.add(oldEdition);







        addField(card,"Issue Date",
                issueDateField,300);


        addField(card,"Return Date",
                returnDateField,350);






        JButton issue =
                new JButton("Issue Book");


        JButton reset =
                new JButton("Reset");


        JButton exit =
                new JButton("Exit");




        issue.setBounds(
                220,580,140,40
        );


        reset.setBounds(
                380,580,100,40
        );


        exit.setBounds(
                500,580,100,40
        );



        main.add(issue);

        main.add(reset);

        main.add(exit);







        issue.addActionListener(e -> {


            issueBook();


        });







        reset.addActionListener(e -> {


            nameField.setText("");

            rollField.setText("");

            bookField.setText("");

            issueDateField.setText("");

            returnDateField.setText("");

            categoryBox.setSelectedIndex(0);

            group.clearSelection();


        });






        exit.addActionListener(e -> {


            System.exit(0);


        });






        setVisible(true);


    }






    void addField(
            JPanel panel,
            String text,
            JTextField field,
            int y
    ){


        JLabel label =
                new JLabel(text);


        label.setBounds(
                60,y,130,30
        );


        field.setBounds(
                220,y,250,35
        );



        panel.add(label);

        panel.add(field);


    }







    void issueBook(){


        try{


            LibraryBackend.validateBookIssue(

                    nameField.getText(),

                    rollField.getText(),

                    bookField.getText(),

                    categoryBox.getSelectedItem().toString(),

                    newEdition.isSelected(),

                    oldEdition.isSelected(),

                    issueDateField.getText(),

                    returnDateField.getText()

            );




            JOptionPane.showMessageDialog(
                    this,
                    "Book issued successfully"
            );


        }



        catch(Exception e){


            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );


        }



        finally{


            JOptionPane.showMessageDialog(
                    this,
                    "Operation Completed"
            );


        }


    }


}