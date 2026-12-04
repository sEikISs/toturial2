// jiratheep subsanor 692115009
//I wrote this code myself and did not use generative AI to produce any part of it.

import java.util.Scanner;

import java.util.StringTokenizer;

public static List<String> getTokens()throws FileNotFoundException {
Scanner intop = new Scanner(new File("data.csv"));
List<String> tokens = new ArrayList<>();
while (intop.hasNextLine()) {
    String data = intop.nextLine();
    StringTokenizer tokenizer = new StringTokenizer(data, ",");
    while (tokenizer.hasMoreElements()) {
        tokens.add(tokenizer.nextToken().trim());
    }
}
intop.close();

return tokens;
}
static void linearSearch(double[] arr,double[] arr1, int count, double target) throws FileNotFoundException{
    List<String> tok = getTokens();
    for(int i = 0;i<tok.size();i++){
        double a = Double.parseDouble(tok.get(i));
        int r = i/2;
        if (i%2==0) {
            arr[r] = a;
        } else {
            arr1[r] = a;
        }
    }
    int r=0;
    int c=0;
    boolean f =false;
    
    for(r=0;r<count;r++){
        if (arr[r]==target) {
            c=1;
            r+=1;
            f=true;
            break;
        }else if(arr1[r]==target){
            c=2;
            r+=1;
            f=true;
            break;
        }
    }
    if (f==true) {
        System.out.println(target+" found!! in column "+c+", row "+r);
    } else {
        System.out.println(target+" Notfound");
    }
}

public static void main(String[] args) throws FileNotFoundException{
    
    Scanner sc = new Scanner(System.in);
    double[] col1 = new double[100];
    double[] col2 = new double[100];
    double sum1 =0 ;
    double sum2=0;
    List<String> tok = getTokens();
    double a ;
    int count = tok.size() / 2;


    for(int i = 0;i<tok.size();i++){
        a = Double.parseDouble(tok.get(i));
        int r = i/2;
        if (i%2==0) {
            col1[r] = a;
        } else {
            col2[r] = a;
        }
    }
    for(int i = 0;i<100;i++){
        sum1 += col1[i];
    }
    for(int i = 0;i<100;i++){
        sum2 += col2[i];
    }

    
    
    System.out.printf("Sum of column 1: %.2f%n", sum1);
    System.out.printf("Sum of column 2: %.2f%n", sum2);
    
    while (1<2) {
        System.out.println("Enter number");
        String enter = sc.nextLine();
        if (enter.isEmpty()==false) {
            linearSearch(col1,col2,count,Double.parseDouble(enter));
        } else {
            System.out.println("End.");
            sc.close();
            break;
        }
    }
    
    


}

