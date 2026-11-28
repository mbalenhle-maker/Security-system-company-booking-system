import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class TestBooking {
   public static void main (String[] args) {
            // ---------- SETUP: one customer, one problem type ----------
      Customer mbali = new Customer("Mbali","mbalenhlenella@gmail.com", "0616522193", "Stand-alone");
      ProblemCategory mbalisProblem = new GarageProblem();

      // ---------- TEST 1: prompts are returned and displayed ----------
      System.out.println("TEST 1: Prompts for a garage door problem");
      List<String> prompts = mbalisProblem.getPrompts();
      for (int i = 0; i<prompts.size(); i++) {
         System.out.println(prompts.get(i));
      }
      // Expected: the 4 garage door prompts, one per line
      System.out.println("Number of prompts: " + prompts.size() + " (expected 4)");
      if (prompts.size() == 4) {
         System.out.println("PASS");
      } else {
         System.out.println("FAIL");
      }

      // ---------- TEST 2: Customer ID ----------
      System.out.println("\nTEST 2: Customer ID");
      System.out.println("Actual: " + mbali.getCustomerId() + ", expected: C0");
      // Mbali is the first customer created in this run, so the counter is still 0
      if (mbali.getCustomerId().equals("C0")) {
         System.out.println("PASS");
      } else {
         System.out.println("FAIL");
      }

      // ---------- TEST 3: emergency booking (Yes at position 2) ----------
      System.out.println("\nTEST 3: Emergency booking");
      List<String> answers = new ArrayList<String>();
      answers.add("Yes"); answers.add("No"); answers.add("Yes"); answers.add("The Garage Door broke so its stuck open and I need a new garage door");
      Booking mbalisBooking = new Booking(mbali, mbalisProblem, answers, LocalDate.of(2026,11,30));
      System.out.println("Is this an emergency? " + mbalisBooking.isEmergency() + " (expected true)");
      if (mbalisBooking.isEmergency()) {
         System.out.println("PASS");
      } else {
         System.out.println("FAIL");
      }

      // Time submitted is set by Booking itself, so it can't be a fixed value
      System.out.println("Time submitted: " + mbalisBooking.getTimeSubmitted() + " (expected: the current date and time)");
      if (mbalisBooking.getTimeSubmitted() != null) {
         System.out.println("PASS");
      } else {
         System.out.println("FAIL");
      }

      // ---------- TEST 4: non-emergency booking (No at position 2) ----------
      System.out.println("\nTEST 4: Non-emergency booking");
      List<String> newAnswers = new ArrayList<String>();
      newAnswers.add("No"); newAnswers.add("Yes"); newAnswers.add("No"); newAnswers.add("It just needs maintenance.");
      Booking mbalis2ndBooking = new Booking(mbali, mbalisProblem, newAnswers, LocalDate.of(2026,11,28));
      System.out.println("Is this an emergency? " + mbalis2ndBooking.isEmergency() + " (expected false)");
      if (!mbalis2ndBooking.isEmergency()) {
         System.out.println("PASS");
      } else {
         System.out.println("FAIL");
      }

      // ---------- TEST 5: a new booking starts with the right status and dates ----------
      System.out.println("\nTEST 5: Starting values of a new booking");
      System.out.println("Status: " + mbalis2ndBooking.getStatus() + " (expected Not seen)");
      System.out.println("Completed date: " + mbalis2ndBooking.getCompletedDate() + " (expected null)");
      System.out.println("Maintenance due: " + mbalis2ndBooking.getMaintenanceDue() + " (expected null)");
      if (mbalis2ndBooking.getStatus().equals("Not seen") && mbalis2ndBooking.getCompletedDate() == null && mbalis2ndBooking.getMaintenanceDue() == null) {
         System.out.println("PASS");
      } else {
         System.out.println("FAIL");
      }

      // ---------- TEST 6: marking a job completed ----------
      System.out.println("\nTEST 6: markCompleted()");
      mbalis2ndBooking.markCompleted();
      System.out.println("Status: " + mbalis2ndBooking.getStatus() + " (expected Completed)");
      System.out.println("Completed date: " + mbalis2ndBooking.getCompletedDate() + " (expected today: " + LocalDate.now() + ")");
      System.out.println("Maintenance due: " + mbalis2ndBooking.getMaintenanceDue() + " (expected 6 months after today: " + LocalDate.now().plusMonths(6) + ")");
      if (mbalis2ndBooking.getStatus().equals("Completed") && mbalis2ndBooking.getCompletedDate().equals(LocalDate.now()) && mbalis2ndBooking.getMaintenanceDue().equals(LocalDate.now().plusMonths(6))) {
         System.out.println("PASS");
      } else {
         System.out.println("FAIL");
      }

      // ---------- TEST 7: one customer, many bookings ----------
      System.out.println("\nTEST 7: Same customer on both bookings");
      System.out.println("Same customer object: " + (mbalisBooking.getCustomer() == mbalis2ndBooking.getCustomer()) + " (expected true)");
      if (mbalisBooking.getCustomer() == mbalis2ndBooking.getCustomer()) {
         System.out.println("PASS");
      } else {
         System.out.println("FAIL");
      }
   }
}
  