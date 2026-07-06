package CLI;

import Exceptions.InvalidNumberException;
import Operations.ManagePets.*;
import java.util.Scanner;
import static FuncoesAuxiliares.FuncoesAuxiliares.*;
import static Operations.ManagePets.*;

public class CLI {
    public static void main(String[] args){
        petManagerArt();
        System.out.println(ANSI_GREEN + "✨ Bem vindo(a) ao Pet Manager! ✨\n" + ANSI_RESET);
        boolean isRunning = true;

        while(isRunning) {
            int escolha = -1;
            showMenu();

            while (escolha == -1) {
                escolha = validateUserInput();
            }

            // Código para limpar o ecrã
            System.out.print("\033[H\033[2J");
            System.out.flush();

            switch (escolha) {
                case 1: cadastrarPet(); break;
                case 2: alterarDadosPet(); break;
                case 3: deletarPet(); break;
                case 4: listarPets(); break;
                case 5: procurarPet(); break;
                case 6:
                    System.out.println(ANSI_PURPLE + "👋 A encerrar o sistema..." + ANSI_RESET);
                    try {
                        Thread.sleep(1500);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    isRunning = false;
                    break;
                default:
            }
        }
    }

    public static void showMenu() {
        System.out.println(ANSI_CYAN + "============ 🐾 MENU PRINCIPAL 🐾 ============" + ANSI_RESET);
        System.out.println(ANSI_YELLOW + " [1]" + ANSI_RESET + " Cadastrar um novo pet");
        System.out.println(ANSI_YELLOW + " [2]" + ANSI_RESET + " Alterar os dados do pet cadastrado");
        System.out.println(ANSI_YELLOW + " [3]" + ANSI_RESET + " Deletar um pet cadastrado");
        System.out.println(ANSI_YELLOW + " [4]" + ANSI_RESET + " Listar todos os pets cadastrados");
        System.out.println(ANSI_YELLOW + " [5]" + ANSI_RESET + " Buscar pets por critério");
        System.out.println(ANSI_RED + " [6]" + ANSI_RESET + " Sair");
        System.out.println(ANSI_CYAN + "==============================================" + ANSI_RESET);
        System.out.print(ANSI_YELLOW + "👉 Escolha a operação desejada: \n" + ANSI_RESET);
    }

    public static int getUserInput(){
        Scanner scanner = new Scanner(System.in);
        String choose = scanner.nextLine();
        if(choose.isEmpty()){
            System.out.println("Por favor, insira um número válido.\n");

            return -1;
        }
        int nChoose = Integer.parseInt(choose);
        if(!(nChoose >= 1 && nChoose <= 6)){
            throw new IllegalArgumentException();
        }
        return nChoose;
    }

    public static int validateUserInput(){
        int choose = -1;
        while(choose == -1){
            try {
                choose = getUserInput();
            } catch (IllegalArgumentException e){
                System.out.println("Argumento inválido. Entrada deve ser um inteiro entre 1 e 6. \n");
            }
        }
        return choose;
    }

    public static void petManagerArt(){
        System.out.println("" +
                        "░█████████                ░██       ░███     ░███                                                                 \n" +
                        "░██     ░██               ░██       ░████   ░████                                                                 \n" +
                        "░██     ░██  ░███████  ░████████    ░██░██ ░██░██  ░██████   ░████████   ░██████    ░████████  ░███████  ░██░████ \n" +
                        "░█████████  ░██    ░██    ░██       ░██ ░████ ░██       ░██  ░██    ░██       ░██  ░██    ░██ ░██    ░██ ░███     \n" +
                        "░██         ░█████████    ░██       ░██  ░██  ░██  ░███████  ░██    ░██  ░███████  ░██    ░██ ░█████████ ░██      \n" +
                        "░██         ░██           ░██       ░██       ░██ ░██   ░██  ░██    ░██ ░██   ░██  ░██   ░███ ░██        ░██      \n" +
                        "░██          ░███████      ░████    ░██       ░██  ░█████░██ ░██    ░██  ░█████░██  ░█████░██  ░███████  ░██      \n" +
                        "                                                                                          ░██                     \n" +
                        "                                                                                    ░███████                      \n" +
                        "                                                                                                                  "     );

        System.out.println("" +
                "  /^-^\\          /\\     /\\\n" +
                " / o o \\        {  `---'  }\n" +
                "/   Y   \\       {  O   O  }\n" +
                "V \\ v / V       ~~>  V  <~~\n" +
                "  / - \\          \\  \\|/  /\n" +
                " /    |           `-----'____\n" +
                "(    /    |       /     \\    \\_\n" +
                " ===/___) ||     {       }\\  )_\\_   _\n" +
                "                 |  \\_/  |/ /  \\_\\_/ )\n" +
                "                  \\__/  /(_/     \\__/\n" +
                "                    (__/");

        System.out.println();
        System.out.println();
    }
}
