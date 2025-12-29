package Appchallenge.App;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
@RestController
public class ChallegeController {
  private ChallengeService challengeService;

//     @GetMapping("/challenges")
     public ChallegeController (ChallengeService challengeService){
         this.challengeService=challengeService;

     }
    @GetMapping("/challenges")
     public List<Challenge> getChallenges(){
         return challengeService.getChallenges();
     }
     @PostMapping("/challenges")
    public  ResponseEntity<String> addChallenge(@RequestBody Challenge challenge){
         boolean ischallengeAdd= challengeService.addChallenge(challenge);
         if(ischallengeAdd==true){
             return new ResponseEntity<>( "Challenge added Successfully", HttpStatus.CREATED);
         }
         else{
             return  new ResponseEntity<>("Challenge added Failed",HttpStatus.BAD_REQUEST);
         }
     }
    @GetMapping("/challenges/{month}")
    public ResponseEntity<Challenge> getChallenge(@PathVariable String month){
        Challenge challenge=challengeService.getChallenge(month);
        if(challenge!=null){
            return  new ResponseEntity<>(challenge, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PutMapping("/challenges/{id}")
    public ResponseEntity<String> updateChallenge(@PathVariable long id, @RequestBody Challenge updateChallenge){
         boolean isChallengeUpdate=challengeService.updateChallenge(id,updateChallenge);
         if(isChallengeUpdate==true)
             return new ResponseEntity<>("challenge update  successfully",HttpStatus.OK);
             else
                 return new ResponseEntity<>("challenge is not sucessfully added",HttpStatus.NOT_FOUND);

    }



}
