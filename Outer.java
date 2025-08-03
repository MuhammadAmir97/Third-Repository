public class Outer
 {
         void outerMethod()	
	 {
        		int num = 100;

        		// Local Inner Class inside method
        		class LocalInner
			{
            			void display()
				{
                			System.out.println("Number is: " + num);
				 } 
	                  }
				
					  LocalInner local = new  LocalInner();
        					local.display();
					System.out.println("hii");

  	  }

    		public static void main(String[] args) 
		{
        		Outer o = new Outer();
       			 o.outerMethod(); // Output: Number is: 100
                 }
}   