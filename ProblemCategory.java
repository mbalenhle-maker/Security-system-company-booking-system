import java.util.List;

public abstract class ProblemCategory {

   public ProblemCategory() {
   }
   
   public abstract List<String> getPrompts();
   
   public abstract List<Boolean> emergencyPrompts();
}