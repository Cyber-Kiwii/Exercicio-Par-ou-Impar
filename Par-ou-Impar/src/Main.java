import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> lista = new ArrayList<>();
        System.out.println("Digite qualquer numero:");
        int n1 = scanner.nextInt();
        System.out.println("Digite um numero maior que o primeiro:");
        int n2 = scanner.nextInt();
        System.out.println("Escolha par ou impar");
        String esc = scanner.next();
        for (int i = n2; i >= n1; i--){
            lista.add(i);
        }
        if (esc.equalsIgnoreCase("par")){
            for (int num : lista){
                if (num % 2 == 0){
                    System.out.println(num + "");
                }
            }
        } else if (esc.equalsIgnoreCase("impar")){
            for (int num : lista) {
                if (num % 2 != 0) {
                    System.out.println(num + "");
                }
            }
        }
        else{
            System.out.println("Opção invalida");
        }
    }
}