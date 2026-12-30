/* there are 3 students
   firstly average 
*/

public class marks {
    public static void main(String[] args){
        int s1 = 90;
        int s2 = 79;
        int s3 = 85;
        
        float ave  = (s1 + s2 + s3) / 3.0f ;
        
        System.out.println(ave);
        
        if (ave >= 90){
            System.out.println("Grade A");
        }
        else if (ave >=75){
            System.out.println("Grade B");
        }
        else if (ave >=50){
            System.out.println("Grade C");
        }
        else if (ave >=35){
            System.out.println("Grade D");
        }
        else {
          System.out.println("Fail");
        }
      }
    } 
            
