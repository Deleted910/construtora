
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    static List<Funcionario> funcionarios = new ArrayList<>();
    static List<Construcao> construcoes = new ArrayList<>();
    static List<Vinculo> vinculo = new ArrayList<>();

    public static void main(String[] args) {


        Scanner scan = new Scanner(System.in);


        int escolha = 1000;
        do {


            System.out.println("\n=== SISTEMA DE OBRAS ===");
            System.out.println("1. Cadastrar Funcionário");
            System.out.println("2. Cadastrar Construção");
            System.out.println("3. Atualiza Funcionário");
            System.out.println("4. Listar Funcionários");
            System.out.println("5. Listar Construções");
            System.out.println("6. Remover Funcionario");
            System.out.println("7. Remover Construcao");
            System.out.println("0. Sair");

            escolha = scan.nextInt();

            switch (escolha) {

                case 1:
                    Funcionario.cadastrarFuncionario(scan);
                    break;
                case 2:
                    Construcao.cadastrarObra(scan);
                    break;
                case 3:
                    Funcionario.atualizarFuncionario(scan, scan.next());
                    break;
                case 4:
                    Funcionario.listarFuncionarios(scan);
                    break;
                case 5:
                    Construcao.listarObras(scan);
                    break;
                case 6:
                    Funcionario.removerFuncionario(scan.next());
                    break;
                case 7:
                    Construcao.removerObra(scan.next());
                    break;
                case 0:
                    break;
            }
        } while (escolha != 0);
    }
}














