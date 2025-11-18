import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Funcionario {

    private String cargo;
    private String nome;
    private double salario;
    private List<Construcao> construcoes = new ArrayList<>();
    static List<Funcionario> funcionarios = new ArrayList<>();

    public List<Construcao> getConstrucoes() {

        return construcoes;
    }

    public Funcionario(String cargo, String nome, double salario) {
        this.cargo = cargo;
        this.nome = nome;
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(int salario) {
        if (salario > 0) {
            this.salario = salario;
        }
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        if (cargo != null) {
            this.cargo = cargo;
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null) {
            this.nome = nome;
        }
    }

    public static List<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    private void menuFuncionarios(Scanner scan) {

        int escolha = 1000;
        do {


            System.out.println("\n=== MENU DE FUNCIONARIOS ===");

            System.out.println("1. Alterar Salario");
            System.out.println("2. Alterar Cargo");
            System.out.println("3. Adicionar Construcao");
            System.out.println("4. Remover  Construcao");
            System.out.println("0. Sair");

            escolha = scan.nextInt();

            switch (escolha) {

                case 1:
                    setSalario(scan.nextInt());

                    break;
                case 2:
                    setCargo(scan.next());
                    break;
                case 3:
                    adicionarConstrucao(scan.next());
                    break;
                case 4:
                    removerConstrucao(scan.next());
                    break;
                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } while (escolha != 0);

    }

    public void adicionarConstrucao(String nome) {
        Construcao construcao = Construcao.buscarConstrucao(nome);
        if (construcao != null) {
            construcoes.add(construcao);
        }
    }

    public void removerConstrucao(String nome) {
        Construcao construcao = Construcao.buscarConstrucao(nome);
        if (construcao != null) {
            construcoes.remove(construcao);
        }
    }
    public static void cadastrarFuncionario(Scanner scan){

        System.out.println("infrome o nome");
        String nome = scan.next();

        System.out.println("infrome o cargo");
        String cargo = scan.next();

        System.out.println("infrome o salario");
        Double salario = scan.nextDouble();


        Funcionario funcionario = new Funcionario(cargo, nome, salario);
        funcionarios.add(funcionario);
    }

    public static void atualizarFuncionario(Scanner scan, String nome){
        Funcionario funcionario = buscarFuncionario(nome);
        if(funcionario == null){
            return;
        }

        funcionario.menuFuncionarios(scan);
    }

    public static Funcionario buscarFuncionario(String nome){
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getNome().equals(nome)) {
                return funcionario;
            }
        }
        return null;
    }

    public static void listarFuncionarios(Scanner scan) {

        for(Funcionario funcionario : funcionarios){
            System.out.println(funcionario.getNome() + " "  + funcionario.getCargo() + " " + funcionario.getSalario());
            for(Construcao construao : funcionario.getConstrucoes()){
                System.out.println(construao.getNome());
            }
        }
    }
    public static void removerFuncionario(String nome){
        funcionarios.removeIf(funcionario -> funcionario.getNome().equals(nome));
    }
}
