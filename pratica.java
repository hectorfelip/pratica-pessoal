import java.util.Scanner; import java.util.random.*; import java.util.ArrayList;

public class pratica {

    public static void main(String[] args) throws InterruptedException {
        Scanner scn = new Scanner(System.in);
        ArrayList<Double> notas = new ArrayList<>();
        int bimestres;
        double nota;

        // define a quantidade de bimestres
        System.out.println("Quantos bimestres o aluno estudou? ");
        bimestres = scn.nextInt();

        Thread.sleep(1000);

        for ( int i = 1; i <= bimestres; i++){
            System.out.println("Insira a nota do aluno! ");
            nota = scn.nextDouble();
            notas.add(nota);
        }

        System.out.println(notas.get(0) + notas.get(1) + notas.get(2) + notas.get(3));

    }
}