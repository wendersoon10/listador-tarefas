import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int opc, i;
    opc = 1;


    String atv;
    int tarefaremov;

    ArrayList<String> tarefas = new ArrayList<>();


    while(opc != 0) {
        System.out.println("\n=====SISTEMA DE TAREFAS=====");
        System.out.println("1. Adicionar tarefa ");
        System.out.println("2. Listar Tarefas");
        System.out.println("3. Remover tarefa ");
        System.out.println("0. Para sair");
        System.out.println("Escolha uma opção: ");
        opc = sc.nextInt();

        switch(opc) {
            case 1:
                System.out.println("Opção 1 selecionada: Adicionar tarefa");
                System.out.println("Adicione uma tarefa: ");
                sc.nextLine();
                atv = sc.nextLine();
                tarefas.add(atv);
                break;

            case 2:
                System.out.println("Opção 2 selecionada: Listar Tarefas");
                for(i = 0; i < tarefas.size(); i++) {
                    System.out.println(i+1 + "." + tarefas.get(i));
                }
                break;

            case 3:
                System.out.println("Opção 3 selecionada: Remover tarefa");
                System.out.println(tarefas);

                if (tarefas.size() == 0) {
                    System.out.println("Lista vazia");

                    continue;
                } else {
                    System.out.println("Qual tarefa deseja remover? ");
                    tarefaremov = sc.nextInt(); }

                if (tarefaremov > 0 && tarefaremov <= tarefas.size()) {
                    tarefas.remove(tarefaremov-1);
                    System.out.println("Tarefa removida com sucesso");}

                if (tarefaremov > tarefas.size()) {
                    System.out.println("Tarefa inválida! ");

                }
            case 0:
                System.out.println("Programa finalizado");
                    break;
                    default:
                        System.out.println("Opção inválida!");
                    break;

                }
    }
     sc.close();
    }


        }
