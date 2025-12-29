package Appchallenge.App;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
@Service
public class ChallengeService {
    private List<Challenge> challenges=new ArrayList<>() ;
    private long NextId=1L;
    public ChallengeService(){

        Challenge challenge1=new Challenge(1l,"january"," learn java programmer");
        challenges.add(challenge1);

    }
    public List<Challenge> getChallenges()
    {
        return challenges;
    }
    public boolean addChallenge( Challenge challenge){
        if(challenges!=null){
            challenge.setId(NextId++);
            challenges.add(challenge);
            return  true;
        }
        else{
            return false;

        }

    }

    public Challenge getChallenge(String month){
        for(Challenge challenge:challenges){
            String ChallengeMonth=challenge.getMonth();

            if(challenge.getMonth().equalsIgnoreCase(month.toLowerCase()) && ChallengeMonth!=null)
            {return challenge;
           }
        }
        return null;
    }
    public boolean updateChallenge(long id,Challenge updateChallenge){
        for(Challenge challenge:challenges){
            if(challenge.getId().equals(id)){
                challenge.setMonth(updateChallenge.getMonth());
                challenge.setDescription(updateChallenge.getDescription());
                return true;
            }
        }
        return false;

    }



}
