import java.util.List;
import java.util.ArrayList;

public class GateProblem extends ProblemCategory {
    private List <String> prompts;

    public GateProblem () {
        prompts = new ArrayList <String>();
        prompts.add("Do you need to install a new gate or remote controller? Enter Yes/No");
        prompts.add("Is this a maintenance issue? Enter Yes/No");
        prompts.add("Is the property unsecured right now (gate stuck open, someone locked out or in)? Enter YES/NO ONLY");
        prompts.add("What exactly is the gate doing?");
        
        
    }

    @Override
    public List <String> getPrompts() {
        ArrayList <String> newPrompts = new ArrayList <String>(); 
        for (int i = 0; i<prompts.size(); i++) {
            newPrompts.add(prompts.get(i));
        }
        return newPrompts;    
    }
    
    public List<Boolean> emergencyPrompts() {
      List<Boolean> emergency = new ArrayList<Boolean>();
      for (int i = 0; i<prompts.size(); i++) {
         if (i==2) {
            emergency.add(true);
         }else { 
            emergency.add(false);
         }
      }
      return emergency;
    }  
    
}