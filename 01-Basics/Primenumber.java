
public class Primenumber {


    public static void main(String[] args)
    {
        for(int n=2;n<100;n++)
        {
            boolean isPrime = checkforPrime(n);
        if(isPrime == true)
        {
                System.out.println("prime number:"+n);
        }}
        
    }
        public static boolean checkforPrime(int n)
        {
            
            
            for(int i=2; i<n; i++)
            {
                if(n%i==0)
                {
                    return(false);
                }
               
            }  return true;
        }
        

        
        

    }
    

