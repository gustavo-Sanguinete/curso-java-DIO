import java.util.Scanner;
public class MinhaClasse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o primeiro nome:");
        String primeiroNome = sc.nextLine();
        System.out.println("Digite o segundo nome:");
        String segundoNome = sc.nextLine();
        String nomeCompleto = nomeCompleto(primeiroNome, segundoNome);
        System.out.println("Nome completo: " + nomeCompleto);
        sc.close();
    }  
    public static String nomeCompleto(String primeiroNome, String segundoNome) {
        return primeiroNome + " " + segundoNome;
    } 
   
}
