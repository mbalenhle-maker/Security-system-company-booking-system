import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.List;

public class BookingStorage {
   private static final String FILE_NAME = "bookings.csv";

   public static void save(Booking booking) throws IOException {
      File file = new File(FILE_NAME);
      boolean newFile = !file.exists() || file.length() == 0;
      PrintWriter out = new PrintWriter(new FileWriter(file, true));
      if (newFile) {
         out.println("Time submitted,Emergency,Customer ID,Name,Email,Phone,Customer type,Service,Requested date,Status,Answers");
      }
      Customer c = booking.getCustomer();
      String allAnswers = "";
      List<String> answers = booking.getAnswers();
      for (int i = 0; i<answers.size(); i++) {
         if (i > 0) {
            allAnswers = allAnswers + " | ";
         }
         allAnswers = allAnswers + answers.get(i);
      }
      String emergency = "Normal";
      if (booking.isEmergency()) {
         emergency = "EMERGENCY";
      }
      out.println(clean(booking.getTimeSubmitted().toString()) + "," + clean(emergency) + "," + clean(c.getCustomerId()) + "," + clean(c.getName()) + "," + clean(c.getEmail()) + "," + clean(c.getPhone()) + "," + clean(c.getCustomerType()) + "," + clean(booking.getProblem().getClass().getSimpleName()) + "," + clean(booking.getRequestedDate().toString()) + "," + clean(booking.getStatus()) + "," + clean(allAnswers));
      out.close();
   }

   
   private static String clean(String text) {
      return "\"" + text.replace("\"", "\"\"") + "\"";
   }
}