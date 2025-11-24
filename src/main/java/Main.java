
public class Main {
  public static void main(String[] args) {
    System.out.println("Hello world!");
    for (int i = 0; i < 10; i++){
      if(i>0 && i<9){
        System.out.print("O");
        for (int j = 2; j < 10; j++){
          System.out.print(" ");
        }
        System.out.println("O");
      }
      else {      
          for(int j = 0; j < 9; j++){
            System.out.print("O");
          }
         System.out.println("O");
      }
    }
    int p1=0;
    int p2=9;
    for(int i=0; i<10; i++){
      for(int j =0; j<p2; j++){
        System.out.print(" ");
      }
      for(int j =0; j<p1; j++){
        System.out.print("O");
      }
      System.out.println("O");
      p1++;
      p2--;
    }
    int p3=0;
    int p4=9;
    for(int i=0; i<10; i++){
      if(i<9){
        for(int j =0; j<p4; j++){
          System.out.print(" ");
        }
        if(i>1){
          System.out.print("O");
        }
        for(int j =1; j<p3; j++){
          System.out.print(" ");
        }
        System.out.println("O");
        p3++;
        p4--;
      }
      else{
        for(int j =0; j<9; j++){
          System.out.print("O");
        }
        System.out.println("O");
      }
    }
  }
}

