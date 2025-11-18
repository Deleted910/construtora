import java.util.ArrayList;
import java.util.Scanner;

public class Construcao {

    private String nome;
    private String endereco;
    private int data;
    private String funcionario;
    static ArrayList<Construcao> construcoes = new ArrayList<>();
    static ArrayList<Funcionario> funcionarios = new ArrayList<>();
    public String getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(String funcionario) {
        if (funcionario != null) {
            this.funcionario = funcionario;
        }
    }

    public Construcao(String nome, String endereco, int data) {
        setNome(nome);
        setEndereco(endereco);
        setData(data);
    }

    public static Construcao buscarConstrucao(String nome){
        for(Construcao construcao: construcoes){
            if(construcao.getNome().equals(nome)){
                return construcao;
            }
        }
        return null;
    }

    public static void atualizarContrucao(Scanner scan, String nome){
        Construcao construcao = buscarConstrucao(nome);
        if(construcao == null){
            return;
        }
        construcao.menuAtualizacao(scan);
    }
   private void menuAtualizacao(Scanner scan){
        int escolha = 1000;
        do{


            System.out.println("\n=== MENU DE OBRAS ===");
            System.out.println("1. Alterar data de inicio");
            System.out.println("2. Alterar endereco");
            System.out.println("0. Sair");

            escolha = scan.nextInt();
            scan.nextLine();
            switch (escolha) {

                case 1:
                    setData(scan.nextInt());
                    break;
                case 2:
                    setEndereco(scan.nextLine());
                    break;
                case 0:
                    break;

                default: System.out.println("Opção inválida!"); break;
            }
        }while(escolha != 0);
    }







    public int getData() {
        return data;
    }

    public void setData(int data) {
        if (data>0) {
            this.data = data;
        }
    }
    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        if (endereco != null) {
            this.endereco = endereco;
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
    public static void cadastrarObra(Scanner scan){
        System.out.println("infrome o nome da obra");
        String obra = scan.nextLine();

        System.out.println("infrome o endereco da obra");
        String endereco = scan.nextLine();

        System.out.println("informe a data da obra");
        int data = scan.nextInt();

        Construcao construao = new Construcao(obra, endereco, data);
        construcoes.add(construao);
    }

    public static void listarObras(Scanner scan) {
        for(Construcao construcao : construcoes){
            System.out.println(construcao.getNome() + " " + construcao.getEndereco()+" "+ construcao.getData());
            for(Funcionario funcionario : Funcionario.getFuncionarios()){
                if(funcionario.getConstrucoes().contains(construcao)){
                    System.out.println(funcionario.getNome());
                }
            }
        }
    }

    public static void removerObra(String nome){
        construcoes.removeIf(construcao -> construcao.getNome().equals(nome));
    }


}
