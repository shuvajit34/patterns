public class pattern21 {
    void pattern1(){
               int m=5;
               for(int i=5;i >=1;i--)
               {
                for(int j=1;j<=i;j++)
                {
                    System.out.print(j+"");
                }
                for(int k=1;k<=2*(m-i);k++)
                {
                    System.out.print(" ");
                }
                    for(int p=i;p>=1;p--)
                    {
                        System.out.print(p+"");
                    }
                System.out.println();
               }
    }
    void pattern2()
    {
        int a=0;
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
            System.out.print(a);
            a++;
        }
            System.out.println();
    }
        int n=5;
        for(int i = 1; i <= 3; i++) {
            for (int j = i; j <= 3; j++) {
                System.out.print(n);
                n--;
            }
            System.out.println();
        }
    }
    void pattern3()
    {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
            System.out.print(i);
        }
            System.out.println();
    }
        for(int i = 4; i >= 1; i--) {
            for (int j = i; j >= 1; j--) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
   
     void patern4 ()
    {
        for(int i =1;i<=5;i++)
        {
           for (int j=i+1;j<=5;j++)
           {
              System.out.print(" ");
           }
           for(int k=1;k<=i;k++)
           {
            System.out.print(i+" ");
           }
           System.out.println();
        }
        for(int i=4;i>=1;i--)
        {
            for(int j=4;j>=i;j--)
            {
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++)
            {
                System.out.print(i+" ");
            }
            System.out.println(" ");
        }
    }
     void patern5 ()
    {
        for(int i =1;i<=9;i+=2)
        {
           for (int j=i+2;j<=9;j+=2)
           {
              System.out.print(" ");
           }
           for(int k=1;k<=i;k++)
           {
            System.out.print(i);
           }
           System.out.println();
        }
        for(int i=7;i>=1;i-=2)
        {
            for(int j=7;j>=i;j-=2)
            {
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++)
            {
                System.out.print(i);
            }
            System.out.println(" ");
        }
    }
    void pattern6()
    {
        for (int i = 5; i >= 1; i--) {
            for (int j = i; j >= 1; j--) {
            System.out.print(i);
        }
            System.out.println();
       }
        for(int i = 2; i <= 5; i++) {
            for (int j = i; j >=1 ; j--) 
            {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        pattern21 p = new pattern21();
        p.pattern1();
        p.pattern2();
        p.pattern3();
        p.patern4();
        p.patern5();
        p.pattern6();
    }
}
