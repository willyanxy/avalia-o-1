import java.util.Scanner;

public class ConversaoTemperatura {

 public static void main(String[] args){
  Scanner entrada = new Scanner(System.in);

  System.out.print("digite a temperatura em graus celsius:");
  double c =entrada.nextDouble();
  double f = (c*9/5)+32;
  Double k = c+273.15;
  System.out.println("Temperatura em Celsius:"+c);
  System.out.println("Temperatura em fahrenheit"+f);
  System.out.println("Temperatura em Kelvin"+k);

   entrada.close();

 }
    
}
