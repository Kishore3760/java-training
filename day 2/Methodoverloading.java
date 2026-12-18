

class Methodoverloading {

        static void add( int a, int b)
        {
            System.out.println("sum:"+(a+b));
        }
        static void add( int a, float b)
        {
            System.out.println("sum:"+(a+b));
        }
        
            public static void main(String[] args) {
                add(5,5);
                add(10,10.4f);

          } 
        //   create a class billing having 
        // method generatbill()
        // hadlind three different case s
        // 1.price * quantity without return type 
        // and print it via main function
        // 3. return the tax amount after
        // appying 12% gst
        


}
