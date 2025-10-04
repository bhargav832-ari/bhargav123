public class car {
    String  brand;
    int year;
   void display() {
        System.out.println( "brand :" + brand);
    }
            public static void main(String[] args)
     {
        car c1 = new car();
        c1.brand = "bmw" ;
        c1.year = 3488 ;
        c1.display();
        
        {
            car c2 = new car();
            c2.brand = "hero" ;
            c2.year = 8900 ;
            c2.display();
            
        }
     }  
}

