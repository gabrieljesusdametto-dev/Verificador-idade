import java.util.Scanner;

public class verificadorIdade{
    public static void main(String[] args) {

        int idade;

        System.out.println("Qual sua idade?");
        Scanner entradaUsuario = new Scanner(System.in);
        idade = entradaUsuario.nextInt();

        if (idade <= 10){
            System.out.println("criança");
} else if (idade <= 17){
            System.out.println("adolescente");
} else if (idade < 65){
            System.out.println("adulto");
} else if (idade >= 65){
            System.out.println("idoso");
}
    }  
}
