import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Booking {
   private Customer customer;
   private ProblemCategory problem;
   private List<String> answers;
   private String status;
   private LocalDate requestedDate;
   private LocalDate completedDate;
   private LocalDate maintenanceDue;
   private LocalDateTime timeSubmitted;
   
     
   public Booking(Customer customer, ProblemCategory problem, List<String> answers, LocalDate requestedDate) {
      this.customer = customer;
      this.problem = problem;
      this.answers = new ArrayList<String>(answers);
      this.status = "Not seen";
      this.requestedDate = requestedDate;
      this.completedDate = null;
      this.maintenanceDue = null;
      this.timeSubmitted = LocalDateTime.now();
   }
   
   public Customer getCustomer() { return customer;}
   public ProblemCategory getProblem() { return problem;}
   public List<String> getAnswers() { return new ArrayList<String>(answers);}
   public LocalDate getRequestedDate() { return requestedDate;}
   public String getStatus() { return status;}
   public LocalDate getCompletedDate() { return completedDate; }
   public LocalDate getMaintenanceDue() { return maintenanceDue; }
   public LocalDateTime getTimeSubmitted() { return timeSubmitted;}
   
   
   public void markCompleted() {
      this.status = "Completed";
      this.completedDate = LocalDate.now();
      this.maintenanceDue = completedDate.plusMonths(6);
   }
   
   public boolean isEmergency() {
      List <Boolean> prompts = problem.emergencyPrompts();
       for (int i = 0; i<prompts.size(); i++) {
         if (prompts.get(i).equals(true) && i<answers.size() && answers.get(i).equalsIgnoreCase("Yes")){
          return true;
         }
      }
      return false;
    }     
        
                   
}        
      
      
      
   