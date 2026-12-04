import java.util.Scanner;
import java.util.Vector;
import java.util.StringTokenizer;

public List<String> getTokens()throws FileNotFoundException {
Scanner intop = new Scanner(new File("data.csv"));
String data=intop.next();

List<String> tokens = new ArrayList<>();
StringTokenizer tokenizer = new StringTokenizer(data, ",");
while (tokenizer.hasMoreElements()) {
tokens.add(tokenizer.nextToken());
}
return tokens;
}

public static void main(String[] args){
    Scanner in = new Scanner(new File("data.csv"));
    Scanner sc = new Scanner(System.in);
    double[] col1 = new double[100];
    double[] col2 = new double[100];
    int count = 0;
    String line ;
    for(int i = 0;in.hasNextLine();i++){
        in.hasNext();
    }
    while (true) {
        
        break;
    }
    System.out.printf("Sum of column 1: %.2f%n", sum1);
    


}

