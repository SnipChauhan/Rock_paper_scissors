import java.util.*;
class Rock_paper{
 public static void main(String[] args){
   System.out.print("You Can Enter \"Rock\", \"Paper\" and \"Scissors\":");
    Scanner sc= new Scanner(System.in);
    String usercho=sc.nextLine().toLowerCase();

    String[] choices={"rock","paper","scissors"};
    Random random=new Random();
    String comcho=choices[random.nextInt(3)];

    

    if(usercho.equals("rock")|| usercho.equals("paper")||usercho.equals("scissors")){
         
        System.out.println(" \nYou can Choices: "+usercho+"\n");
        System.out.println("Computer Choices: "+comcho+"\n");

        if(usercho.equals(comcho)){
        System.out.println("Draw Between User And Computer:\n");
    }
    else if(
        (usercho.equals("rock")&& comcho.equals("scissors"))||
        (usercho.equals("scissors")&& comcho.equals("paper"))||
        (usercho.equals("paper")&& comcho.equals("rock")))
        {
            System.out.println("You Can Win:\n");

        }
        else{
            System.out.println("Computer is  Win:\n");
        }
    }

else{
    System.out.println("\nInvalid Input From User,Please Enter Again:");
}
           
 }
}