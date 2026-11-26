/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pm_prova2_m;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author glbra
 */
public class PM_Prova2_M {

    public static void exibirVeiculos(){//funcionalidade 2

    }

    public  static void exibirAlugueis(){//funcionalidade 3

    }

    public static void exibirApenasVeiculosDisponiveis(){//funcionalidade 4

    }

    public static void removerVeiculoEmManu(int indice, ArrayList<Veiculo> veiculosCadastrados){//funcionalidade 7
        veiculosCadastrados.remove(indice);
    }

    public static void menu(){//gerencia o acesso do usuário  as funcionalidades

        System.out.println("DIGITE O NUM DE UMA OPC || DIGITE -1 PARA SAIR");
        System.out.println("1. Associar veículos a um aluguel");
        System.out.println("2. Exibir todos os veículos cadastrados");//ok
        System.out.println("3. Exibir todos os alugueis cadastrados");
        System.out.println("4. Exibir apenas veículos disponíveis");
        System.out.println("5. Avaliar objetos que implementam a interface Avaliavel");
        System.out.println("6. Realizar inspeção em veículos que implementam a interface Inspecionavel");
        System.out.println("7. Remover veículos em manutenção do sistema");//ok

        /* 
        Scanner scanner = new Scanner(System.in);

        int controle = 0;

        do{
            controle = scanner.nextInt();
            //if-else-if aninhado, segundo o valor de controle, para determinar qual função chamar.
            //se controle for != da faixa esperada ou se controle == -1, finalizar.
        }while(controle>0 && controle<=7);

        scanner.close();
        */
    }

    public static void criaVeiculosEAlugueis(){
        
        //cria 3 veículos conforme a última linha do enunciado
        Carro carro1 = new Carro(null, null, 0, 0, 0, null,4,'a');
        Moto moto1 = new Moto(null, null, 0, 0, 0, null,0);
        Van van1 = new Van(null, null, 0, 0, 0, null,0,'a');

        //cria 2 aluguéis
        AluguelBasico aluguelBasico1 = new AluguelBasico(null, 0, 0, null);
        AluguelPremiun aluguelPremiun1 = new AluguelPremiun(null, 0, 0, null);

    }

    /**
     * @param args the command line arguments
     * @param carro1 
     */
    public static void main(String[] args, Veiculo carro1) {

        //!! fazer um método na classe main, para criar 3 veículos e 2 alugueis assim que o programa for executado
        criaVeiculosEAlugueis();

        //armazenar veículos cadastrados no sistema:
        ArrayList<Veiculo> veiculosCadastrados = new ArrayList<>();
        ArrayList<Carro> carrosCadastrados = new ArrayList<>();
        ArrayList<Moto>  motosCadastradas = new ArrayList<>();
        ArrayList<Van> vanCadastradas = new ArrayList<>();

        //armazenar alugueis:
        ArrayList<Aluguel> alugueisCadastrados = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);

        int controle = 0;

        /* 
        do{
            menu();
            controle = scanner.nextInt();
            //if-else-if aninhado, segundo o valor de controle, para determinar qual função chamar.
            //se controle for != da faixa esperada ou se controle == -1, finalizar.
        }while(controle>0 && controle<=7);
        */

        menu();
        controle = scanner.nextInt();

        while(controle>0 && controle<=7){
    
            //if-else-if aninhado, segundo o valor de controle, para determinar qual função chamar.

            if(controle==2){
                System.out.println(veiculosCadastrados);
            }else if(controle==7){
                int indice = scanner.nextInt();
                removerVeiculoEmManu(indice, veiculosCadastrados);
                System.out.println(veiculosCadastrados);
            }else if(controle==3){
                System.out.print(alugueisCadastrados);
            }
            //se controle for != da faixa esperada ou se controle == -1, finalizar.

            menu();
            controle = scanner.nextInt();
        }

        scanner.close();
    }
    
}
