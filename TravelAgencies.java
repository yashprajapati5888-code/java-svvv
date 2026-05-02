import java.util.*;
class TravelAgencies {
    private int regno;
    private String agencyname;
    private String packagetype;
    private int price;
    private boolean flightFacility;

     TravelAgencies(int regno, String agencyname, String packagetype,int price, boolean flightFacility){
        this.regno = regno;
        this.agencyname = agencyname;
        this.packagetype = packagetype;
        this.price = price;
        this.flightFacility= flightFacility;   
      }
      public int getregno(){
        return this.regno;
     }
     public void setregno(int regno){
        this.regno = regno;
     }

     public String getagencyname(){
        return agencyname;
     }

     public void setagencyname(String agencyname){
        this.agencyname = agencyname;
     }

     public String getpackagetype(){
        return packagetype;
     }

     public void setpackagetype(String packagetype){
        this.packagetype = packagetype;
     }

     public int getprice(){
        return price;
     }

     public void setprice(int price){
        this.price = price;
     }

     public boolean getflightFacility(){
        return flightFacility;
     }

     public void setflightFacility(boolean  flightFacility){
        this.flightFacility = flightFacility;
     }

     public class Solution{
        static int FindAgencyWithHighestPackagePrice
        (TravelAgencies[] arr){
            int max = 0;
            for(TravelAgencies agency : arr){
                if(agency.getprice()>max){
                    max = agency.getprice();
                }
            }
            return max;

        }
        static TravelAgencies agencyDetailsForGivenIdAndType(TravelAgencies[] arr,int regno, String packageType){

                for(TravelAgencies agency : arr){
                    if(agency.getflightFacility() && agency.getregno()==regno && TravelAgencies.getpackageType().equalsIgnoreCase(packagetype)){
               return TravelAgencies; 
                    
 }
}
                return null;
            }
              public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        TravelAgencies[] arr = new TravelAgencies[n];
        for(int i=0;i<n;i++){
            int regno = sc.nextInt();
            sc.nextLine();
            String agencyname = sc.nextLine();
            String packagetype = sc.nextLine();
            int price = sc.nextInt();
            boolean flightFacility = sc.nextBoolean();

            TravelAgencies  t =  new TravelAgencies(regno, agencyname, packagetype, price, flightFacility);
            arr[i] = t; 
        }
        int regNo = sc.nextInt();
        sc.nextLine();
        String packageType = sc.nextLine();
        System.out.println("------------------\nOutput\n----------------------        ");

        int highestPrice = FindAgencyWithHighestPackagePrice(arr);
        TravelAgencies agency = agencyDetailsForGivenIdAndType(arr, regNo, packageType);
        System.out.println(highestPrice);
        if(agency!=null){
            System.out.println(agency.getagencyname()+":"+agency.getprice());

     }
    }

    
}
