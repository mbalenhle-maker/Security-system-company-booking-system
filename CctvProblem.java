import java.util.List;
import java.util.ArrayList;

public class CctvProblem extends ProblemCategory {
    private List <String> prompts;

    public CctvProblem () {
        prompts = new ArrayList <String>();
        prompts.add("Do you need to install new cctv cameras? Enter Yes/No ONLY");
        prompts.add("Is this a maintenance issue? Enter Yes/No ONLY");
        prompts.add("Are your cameras not working at all right now? Enter Yes/No ONLY");
        prompts.add("What exactly is the cctv doing?");
        
        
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