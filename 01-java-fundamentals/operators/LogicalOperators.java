public class LogicalOperators{
  public static vid main(String[] args){
    int a = 10; int b = 5; int c = 20;

    System.out.println( a > b && c > a );
    System.out.println( a < b || c > a);
    System.out.println( a > b && c < a);
    System.out.println( !(a > b));
    System.out.println(!( a < b));
  }
}
