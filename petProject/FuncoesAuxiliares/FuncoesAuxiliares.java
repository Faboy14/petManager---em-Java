package FuncoesAuxiliares;

import java.nio.file.Path;
import java.text.Normalizer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static Operations.ManagePets.procurarPet;

public class FuncoesAuxiliares {

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_BOLD = "\u001B[1m";

    public static String normalizar(String string) {
        string = Normalizer.normalize(string, Normalizer.Form.NFD);
        string = string.replaceAll("[^\\p{ASCII}]", "");
        return string.toLowerCase();
    }

    public static Path pathParaAlterar() {
        Scanner scanner = new Scanner(System.in);
        System.out.println(ANSI_CYAN + "🔍 Busque o pet desejado." + ANSI_RESET);
        Map<Integer, Path> petsEncontrados = procurarPet();

        System.out.print(ANSI_YELLOW + "👉 Escolha o índice do pet que deseja modificar: " + ANSI_RESET);
        int indicePetParaModificar = 0;

        while (true) {
            try {
                String temp = scanner.nextLine();
                indicePetParaModificar = Integer.parseInt(temp);
                break;
            } catch (NumberFormatException e) {
                System.out.println(ANSI_RED + "❗ A escolha deve ser feita digitando um número. Tente novamente. ❗" + ANSI_RESET);
            }
        }

        Path pathParaModificar;
        while (true) {
            if (petsEncontrados.containsKey(indicePetParaModificar)) {
                pathParaModificar = petsEncontrados.get(indicePetParaModificar);
                break;
            }
            System.out.println(ANSI_RED + "❗ Índice inválido, tente novamente. ❗" + ANSI_RESET);
            indicePetParaModificar = scanner.nextInt();
        }
        return pathParaModificar;
    }

    public static double idadePetCadastro() {

        Double idade = 0.0;

        while (true) {
            Scanner scanner = new Scanner(System.in);
            String[] respostaFormato = scanner.nextLine().split("-");
            if (respostaFormato.length == 0) {
                System.out.println("❗ O formato da resposta deve ser IDADE-A ou IDADE-M ❗");
                continue;
            }
            Arrays.stream(respostaFormato).forEach(String::strip);

            try {
                idade = Double.parseDouble(respostaFormato[0]);
                char unidade = respostaFormato[1].toLowerCase().charAt(0);

                if (idade > 20 || idade < 0) {
                    System.out.println("❗ A idade não pode ser > 20 e < 0. ❗");
                    continue;
                }
                if (unidade == 'm') {
                    idade = idade / 12;
                    break;
                } else if (!(unidade == 'a'))
                    System.out.println("❗ O formato da resposta deve ser IDADE-A ou IDADE-M ❗");

            } catch (NumberFormatException | IndexOutOfBoundsException e) {
                System.out.println("❗ O formato da resposta deve ser IDADE-A ou IDADE-M ❗");
            }
        }

        return idade;
    }

    public static Map<Integer, String> getCriteriosUsuario() {
        int eRespostaValida = -1;
        int nCriterios = -1;
        Scanner scanner = new Scanner(System.in);
        Map<Integer, String> criterios = new HashMap<>(); // <indice na lista da escolha do critério, valor desejado para esse campo>

        while (eRespostaValida == -1) {
            try {
                System.out.println("Escolha se deseja buscar pets por 1 ou 2 critérios adicionais. (Digite 1 ou 2):");
                nCriterios = scanner.nextInt();
                scanner.nextLine();
                if (nCriterios == 1 || nCriterios == 2) {
                    eRespostaValida = 1;
                } else
                    System.out.println("❗ Resposta inválida. Por favor, tente novamente. ❗");
            } catch (InputMismatchException e) {
                System.out.println("❗ Por favor, digite 1 ou 2. ❗");
            }
        }

        while (nCriterios > 0) {
            eRespostaValida = -1;
            while (eRespostaValida == -1) {
                System.out.println("Escolha o critério:\n" +
                        "1. Nome ou sobrenome.\n" +
                        "2. Tipo\n" +
                        "3. Sexo\n" +
                        "4. Endereço\n" +
                        "5. Idade\n" +
                        "6. Peso\n" +
                        "7. Raça");

                String escolha = scanner.nextLine();
                if (escolha.isEmpty()) {
                    System.out.println("❗ Por favor, escolha um número válido.. ❗");
                    continue;
                }

                int nEscolha = 0;

                try {
                    nEscolha = Integer.parseInt(escolha);
                } catch (NumberFormatException e) {
                    System.out.println("❗ Apenas números são aceitos. Tente novamente. ❗");
                    continue;
                }

                if (nEscolha < 1 || nEscolha > 7) {
                    System.out.println("❗ O número que indica a escolha deve ser um inteiro no intervalo [1,7] ❗");
                    continue;
                }

                System.out.println("Digite o valor que deseja que o critério escolhido armazene ao buscar:");
                String valorEscolha = scanner.nextLine().strip();
                criterios.put(nEscolha, valorEscolha);
                eRespostaValida = 1;
            }
            nCriterios--;
        }

        return criterios;
    }

    public static String geraNomeFicheiro(String nome, String apelido) {
        LocalDateTime localDateTime = LocalDateTime.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmm");
        StringBuilder formattedString = new StringBuilder(localDateTime.format(dateTimeFormatter));
        if (apelido.equals("NÃO INFORMADO"))
            formattedString.append(nome.toUpperCase()).append(".txt");
        else
            formattedString.append(nome.toUpperCase()).append(apelido.toUpperCase()).append(".txt");
        return formattedString.toString();
    }

    public static boolean enderecoValido(String string) {
        int count = 0;
        for (int i = 0; i < string.length(); i++) {
            if (string.charAt(i) == '-')
                count++;
        }
        if (count == 3)
            return true;
        return false;
    }
}

