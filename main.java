public class main {
    public static void main(String[] args) {
        System.out.println("Feet\tMeters\t\t\t\tMeters\tFeet\n------------------------------------------------------");
        

        for (double i = 1.0; i < 11; i++) {
            
            
            double meter = i;
            double foot = i;
            System.out.println(foot+"\t"+footToMeter(foot)+"\t\t\t\t"+meter+"\t"+meterToFoot(meter));
        }
        

    
    }
    public static double footToMeter(double foot){
        double meter = 0.305*foot;
        return meter;

            }

    public static double meterToFoot(double meter){
        double foot = 3.279 * meter;
        return(foot);
    }    

}