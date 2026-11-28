import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

public class BookingSimulator extends JFrame {
   private List <Booking> bookings = new ArrayList <Booking>();
   private List<String> questions;
   private JTextField name;
   private JTextField email;
   private JTextField phone;
   private List <JComboBox<String>> answer = new ArrayList<JComboBox<String>>() ;
   private JTextField dateField;
   private JTextField lastAnswer;
   private ProblemCategory problem;
   private static final Color GOLD = new Color(255, 193, 7);
   private static final Color BLACK = new Color(20, 20, 20);
   private static final Color WHITE = new Color(250, 248, 240);
   
   
   public BookingSimulator() {
      super("Mahlathi System Security - Booking Simulator");
      
      JPanel header = new JPanel();
      JLabel title = new JLabel("Mahlathi System Security");
      title.setFont(new Font("Arial", Font.BOLD, 24));
      title.setForeground(GOLD);
      title.setHorizontalAlignment(SwingConstants.CENTER);
      header.setBackground(BLACK);
      header.add(title);
      add(header, BorderLayout.NORTH);
      
      JPanel body = new JPanel(new BorderLayout());
      body.setBackground(WHITE);
      JLabel heading = new JLabel("Booking Simulator");
      heading.setFont(new Font("Arial", Font.BOLD,20));
      heading.setHorizontalAlignment(SwingConstants.CENTER);
      body.add(heading, BorderLayout.NORTH);
      
      JPanel prompts = new JPanel(new GridLayout(0,2));
      prompts.add(new JLabel("Full Name:"));
      name = new JTextField();
      prompts.add(name);
      prompts.add(new JLabel("Email Address:"));
      email = new JTextField();
      prompts.add(email);
      prompts.add(new JLabel("Cellphone Number:"));
      phone = new JTextField();
      prompts.add(phone);
      prompts.add(new JLabel("What kind of customer are you?"));
      String[] types = {"Select a type","Estate", "Stand-alone household", "School", "Body Corporate", "Office", "Property Manager", "Other"};
      JComboBox<String> customerTypes = new JComboBox<String>(types);
      prompts.add(customerTypes);
      
      JPanel questionPanel = new JPanel(new GridLayout(0,2));
      questionPanel.setBackground(WHITE);      
      
      prompts.add(new JLabel("What kind of service do you require from us?"));
      String[] services = {"Select a service...", "Garage Door", "CCTV", "Gate"};
      JComboBox<String> options = new JComboBox<String>(services);
      prompts.add(options);

      options.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent e) {
            String choice = (String) options.getSelectedItem();
            problem = null;
            if (choice.equals("Garage Door")) {
               problem = new GarageProblem();
            } else if (choice.equals("CCTV")) {
               problem = new CctvProblem();            
            } else if (choice.equals("Gate")) {
               problem = new GateProblem();         
            }
            questionPanel.removeAll();
            answer.clear();
            lastAnswer = null;
            if (problem != null) {
            questions = problem.getPrompts();
            for (int i = 0; i<questions.size()-1; i++) {
               questionPanel.add(new JLabel(questions.get(i)));
               String[] choices = {"Choose","Yes","No"};
               JComboBox<String> choose = new JComboBox<String>(choices);
               questionPanel.add(choose);
               answer.add(choose);
            }
            questionPanel.add(new JLabel(questions.get(questions.size()-1)));
            lastAnswer = new JTextField();
            questionPanel.add(lastAnswer);
         }
         questionPanel.revalidate();
         questionPanel.repaint();               
        }
       });
       prompts.add(new JLabel("When would you like us to provide our services? Enter date in format yyyy-MM-dd"));
       dateField = new JTextField();
       prompts.add(dateField);  
       
       JButton submit = new JButton("Submit");
       submit.addActionListener(new ActionListener() { 
         public void actionPerformed (ActionEvent e) {
            if (name.getText().trim().isEmpty()) {
               JOptionPane.showMessageDialog(BookingSimulator.this, "Please enter your full name.","Full Name", JOptionPane.ERROR_MESSAGE);
               return;
            }else if(email.getText().trim().isEmpty()) {
               JOptionPane.showMessageDialog(BookingSimulator.this, "Please enter your Email Address.","Email Address", JOptionPane.ERROR_MESSAGE);
               return;
            }else if(phone.getText().trim().isEmpty()) {
               JOptionPane.showMessageDialog(BookingSimulator.this, "Please enter your cellphone number.","Cellphone Number", JOptionPane.ERROR_MESSAGE);
               return;
            }else if(problem==null) {
               JOptionPane.showMessageDialog(BookingSimulator.this, "Please select a service.","Missing service", JOptionPane.ERROR_MESSAGE);      
               return;
            }else if(lastAnswer.getText().trim().isEmpty()) {
               JOptionPane.showMessageDialog(BookingSimulator.this, "Please describe the problem you're experiencing.","Missing description", JOptionPane.ERROR_MESSAGE);
               return;      
            }if (customerTypes.getSelectedIndex() == 0) {
               JOptionPane.showMessageDialog(BookingSimulator.this, "Please select your customer type.","Missing type", JOptionPane.ERROR_MESSAGE);
               return;
            }
            for (int i = 0; i<answer.size(); i++) {
               if (answer.get(i).getSelectedIndex() == 0) {
                  JOptionPane.showMessageDialog(BookingSimulator.this, "Please answer every question.","Missing answers", JOptionPane.ERROR_MESSAGE);
                  return;
               }
            }LocalDate requestedDate;
            try{
               requestedDate = LocalDate.parse(dateField.getText());
            }catch (java.time.format.DateTimeParseException ex) {
               JOptionPane.showMessageDialog(BookingSimulator.this, "Please enter the date in the format yyyy-MM-dd","Date Format Error", JOptionPane.ERROR_MESSAGE);
               return;
            }if (requestedDate.isBefore(LocalDate.now())) {
               JOptionPane.showMessageDialog(BookingSimulator.this, "Please enter a valid date", "Invalid date", JOptionPane.ERROR_MESSAGE);
               return;
            }else {   
               String customerType = (String) customerTypes.getSelectedItem();
               List <String> trueAnswers = new ArrayList <String>();
               for(int i = 0; i<answer.size(); i++) {
                  trueAnswers.add((String) answer.get(i).getSelectedItem());
               }
               trueAnswers.add(lastAnswer.getText().trim());    
               Customer customer = new Customer(name.getText().trim(), email.getText().trim(), phone.getText().trim(), customerType); 
               Booking booking = new Booking(customer, problem, trueAnswers, requestedDate);
               try {
                  BookingStorage.save(booking);
               } catch (java.io.IOException ex) {
                  JOptionPane.showMessageDialog(BookingSimulator.this, "Booking could not be saved.","Save error", JOptionPane.ERROR_MESSAGE);
                  return;
               }
               if (booking.isEmergency()) {
                  System.out.println("ALERT: NEW EMERGENCY from " + customer.getName() + " (" + customer.getPhone() + ")");
               }
               JOptionPane.showMessageDialog(BookingSimulator.this, "Thank you for booking with us! Expect to hear from us soon :-)","Success Message", JOptionPane.INFORMATION_MESSAGE);
               name.setText("");
               email.setText("");
               phone.setText("");
               dateField.setText("");
               customerTypes.setSelectedIndex(0);
               options.setSelectedIndex(0);
            } 
        }     
       });  
       JPanel form = new JPanel(new BorderLayout());
       form.setBackground(WHITE);
       form.add(prompts, BorderLayout.NORTH);
       form.add(questionPanel, BorderLayout.CENTER);
       body.add(form, BorderLayout.CENTER);
       body.add(submit, BorderLayout.SOUTH);
       add(body, BorderLayout.CENTER);
       
       JPanel footer = new JPanel(new GridLayout(4,1));
       footer.setBackground(GOLD);
       JLabel footerheading = new JLabel("Contact Details");
       footerheading.setFont(new Font("Arial",Font.BOLD, 18));
       footer.add(footerheading);
       footer.add(new JLabel("Director: Delly Tshuma"));
       footer.add(new JLabel("Cellphone Number: 0633881190"));
       footer.add(new JLabel("Email address: dummii1966@gmail.com"));
       
       add(footer, BorderLayout.SOUTH);
       
       setSize(700, 650);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setVisible(true);  
   }
   
   public static void main(String[] args) {
   new BookingSimulator();
   }
}   
   
   
       
           