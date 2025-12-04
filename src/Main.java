import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome! ");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a quantidade de alunos: ");
        int quantidade = scanner.nextInt();

        scanner.nextLine();

        Aluno[] alunos = new Aluno[quantidade];

        for (int i = 0; i < alunos.length; i++) {
            alunos[i] = new Aluno();

            System.out.print("Digite o nome do aluno: ");
            String nome = scanner.nextLine();

            System.out.print("Digite a idade do aluno: ");
            int idade = scanner.nextInt();

            scanner.nextLine();

            System.out.print("Digite a matricula do aluno: ");
            int matricula = scanner.nextInt();

            scanner.nextLine();

            int nota1 = 0;
            boolean nota1Sinal = false;
            do {
                System.out.print("Digite a nota 1 do aluno: ");
                nota1 = scanner.nextInt();

                scanner.nextLine();

                if (nota1 >= 0 && nota1 <= 10) {
                    nota1Sinal = true;
                } else {
                    System.out.print("Nota inválida! ");
                }
            } while (!nota1Sinal);

            int nota2 = 0;
            boolean nota2Sinal = false;
            do {
                System.out.print("Digite a nota 2 do aluno: ");
                nota2 = scanner.nextInt();

                scanner.nextLine();

                if (nota2 >= 0 && nota2 <= 10) {
                    nota2Sinal = true;
                } else {
                    System.out.print("Nota inválida! ");
                }
            } while (!nota2Sinal);

            int nota3 = 0;
            boolean nota3Sinal = false;
            do {
                System.out.print("Digite a nota 3 do aluno: ");
                nota3 = scanner.nextInt();

                scanner.nextLine();

                if (nota3 >= 0 && nota3 <= 10) {
                    nota3Sinal = true;
                } else {
                    System.out.print("Nota inválida! ");
                }
            } while (!nota3Sinal);

            alunos[i].setNome(nome);
            alunos[i].setIdade(idade);
            alunos[i].setMatricula(matricula);
            alunos[i].setNota(nota1, nota2, nota3);
        }

        for (int i = 0; i < alunos.length; i++) {
            System.out.print(alunos[i].toString() + " ");
            System.out.println("Média: " + alunos[i].getMedia());
        }

        scanner.close();
    }
}