import java.util.Scanner; import java.util.random.*; import java.util.ArrayList;

public class pratica {

    public static void media(double a, double b){
        double media;
        media = (a + b)/2;
        System.out.println(media);
    }
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        
        double nota1, nota2;

        System.out.println("Qual a nota do aluno? ");
        nota1 = scn.nextDouble();
        System.out.println("Qual a segunda nota do aluno? ");
        nota2 = scn.nextDouble();

        media(nota1,nota2);

    }
}