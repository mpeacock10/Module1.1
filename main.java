public class main {
    public static void main(String[] args) {
        //Formatting the table
        System.out.println("Feet\tMeters\t\t\t\tMeters\tFeet\n------------------------------------------------------");
        
        //For loop that both limits the instances to 10 as well as providing the number for meter and foot
        for (double i = 1.0; i < 11; i++) {
            
            //Foot and meter variables
            double meter = i;
            double foot = i;


            //Calling and printing the foot to meter conversion and vice versa
            System.out.println(foot+"\t"+footToMeter(foot)+"\t\t\t\t"+meter+"\t"+meterToFoot(meter));
        }
        

    
    }
    //Function that converts foot to meter
    public static double footToMeter(double foot){
        double meter = 0.305*foot;
        return meter;

            }

    //Function that converts meter to foot
    public static double meterToFoot(double meter){
        double foot = 3.279 * meter;
        return(foot);
    }    

}
