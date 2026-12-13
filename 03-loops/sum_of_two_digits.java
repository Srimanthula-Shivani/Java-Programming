public class sum_of_two_digits {



    public static void main(String[] args)
    {
        int num = 153;
        int sum = 0;
        int lastdigit;
        while(num>0)
        {
            lastdigit = num%10;
            sum = sum*10+lastdigit;
            num = num/10;
    }
    System.out.println(sum);


    
    }
        

    }
    
    

