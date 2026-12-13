public class MultiplyTable {

    public static void main(String[] args)
    {
        int n =5;
        for (int i=1;i<=n;i++)
        {
            for(int j=1;j<=10;j++)
            {
                System.out.println(i+ " * " +j +" = " + i*j);
            }
            
            System.out.println();
            
        
            
        }

    }
    static int mul(int n,int i)
    {
        return(n*i);
    }
    
}
