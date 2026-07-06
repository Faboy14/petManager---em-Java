package Operations;

import Endereco.Endereco;
import Enums.Sexo;
import Enums.Tipo;
import Exceptions.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import Pet.Pet;
import static FuncoesAuxiliares.FuncoesAuxiliares.*;
import java.util.concurrent.atomic.AtomicInteger;


public class ManagePets {

    // Quem chamar essa função, deve lidar com as seguintes exceções;
    // - Falta de nome e sobrenome -> Falha, deve voltar ao inicio (menu)
    // - Falta de sexo -> Falha, retorna ao inicio
    // - NullPointerException / Number FormatException – A idade e o peso devem ser numeros obrigatoriamente, caso isso falhe, começar novamente.

    public static void cadastrarPet() {
        try(BufferedReader bufferedReader = new BufferedReader(new FileReader("formulario.txt"))){
            Pet pet = new Pet();
            Scanner scanner = new Scanner(System.in);
            String line = "";
            String resposta = "";
            char numPergunta;
            while((line = bufferedReader.readLine()) != null){
                System.out.println(line);
                numPergunta = line.charAt(0);

                if((Character.compare(numPergunta, '1') == 0)){

                    while(true) {
                        String[] respostaNomeApelido = scanner.nextLine().split("\\s+");
                        String nome = respostaNomeApelido[0];

                        if (nome.isEmpty()) {
                            System.out.println("❗ O nome e sobrenome são obrigatórios, tente novamente. ❗");
                            continue;
                        }
                        Pattern pattern = Pattern.compile("[A-za-z]+");
                        if (!pattern.matcher(nome).matches()) {
                            System.out.println("❗ O nome deve conter apenas caracteres. Tente novamente. ❗");
                            continue;
                        }
                        pet.setNome(nome);

                        if (respostaNomeApelido.length < 2){
                            System.out.println("❗ Nome e apelido são obrigatórios, tente novamente. ❗");
                            continue;
                        }

                        if(respostaNomeApelido.length > 2){
                            System.out.println("❗ A resposta deve estar no formato NOME APELIDO, tente novamente. ❗");
                            continue;
                        }

                        String apelido = respostaNomeApelido[1];

                        if (apelido.isEmpty()) {
                            throw new CampoObrigatorioVazioException("❗ apelido do pet é obrigatório. ❗");
                        }
                        Pattern pattern2 = Pattern.compile("[A-za-z]+");
                        if (!pattern2.matcher(apelido).matches()) {
                            throw new IllegalArgumentException("❗ O apelido deve conter apenas caracteres. ❗");
                        }
                        pet.setApelido(apelido);
                        break;
                    }
                }
                if((Character.compare(numPergunta, '2') == 0)) {
                    while(true) {
                        resposta = normalizar(scanner.nextLine().strip().toLowerCase());
                        if (resposta.equals("cachorro")) {
                            pet.setTipoPet(Tipo.Cachorro);
                            break;
                        }
                        if (resposta.equals("gato")) {
                            pet.setTipoPet(Tipo.Gato);
                            break;
                        }
                        System.out.println("❗ Tipo inválido, tente novamente. ❗ \n");
                    }
                }
                if ((Character.compare(numPergunta, '3') == 0)) {
                    while(true) {
                        String sex = scanner.nextLine().strip().toLowerCase();
                        if(sex.isEmpty()){
                            continue;
                        }

                        char sexo = sex.charAt(0);

                        if (Character.compare('m', sexo) == 0) {
                            pet.setSexoPet(Sexo.M);
                            break;
                        } else if (Character.compare('f', sexo) == 0) {
                            pet.setSexoPet(Sexo.F);
                            break;
                        } else {
                            System.out.println("❗ Sexo inválido, por favor tente novamente. ❗");
                        }
                    }
                }
                if ((Character.compare(numPergunta, '4') == 0)) {
                    while(true) {
                        resposta = normalizar(scanner.nextLine().strip().toLowerCase());

                        if (resposta.isEmpty())
                            break;

                        String[] enderecoArray = resposta.split("-");
                        enderecoArray = Arrays.stream(enderecoArray)
                                .map(String::strip)
                                .toArray(String[]::new);
                        // NºCASA CIDADE RUA BAIRRO

                        if (!enderecoValido(resposta)) {
                            System.out.printf("❗ Endereço inválido. Tente novamente ou pressione ENTER para avançar. ❗\n");
                            continue;
                        }
                        String numCasa = enderecoArray[0];
                        String cidade = enderecoArray[1];
                        String Rua = enderecoArray[2];
                        String Bairro = enderecoArray[3];
                        Endereco endereco = new Endereco(numCasa, cidade, Rua, Bairro);
                        pet.setEndereco(endereco);
                        break;
                    }
                }
                if((Character.compare(numPergunta, '5') == 0)) {
                    // adicionar uma forma de verificar se e numero ou nao
                    Double idade = idadePetCadastro();
                    pet.setIdade(idade);
                }
                if((Character.compare(numPergunta, '6') == 0)) {
                    while(true) {
                        try {
                            resposta = normalizar(scanner.nextLine().strip().toLowerCase());
                            if (resposta.isEmpty())
                                continue;
                            Double peso = Double.parseDouble(resposta);
                            if (peso < 0.5 || peso > 60)
                                throw new PesoInvalidoException("❗ O peso não pode ser inferior a 0.5kg e não pode ser superior a 60kg. ❗");
                            pet.setPeso(peso);
                            break;
                        } catch (NumberFormatException e) {
                            System.out.printf("❗ Um número entre 0.5 e 60 deve ser inserido no campo peso. Tente novamente. ❗ \n");
                        }
                    }
                }
                if((Character.compare(numPergunta, '7') == 0)){
                    resposta = normalizar(scanner.nextLine().strip().toLowerCase());
                    if(resposta.isEmpty()) {
                        continue;
                    }
                    Pattern pattern = Pattern.compile("[A-Za-z]+");
                    if (!pattern.matcher(resposta).matches()) {
                        throw new IllegalArgumentException("❗ A raça deve conter apenas caracteres. ❗");
                    }
                    pet.setRaca(resposta);
                    System.out.println();
                    salvarPet(pet);
                    System.out.println("✅ Pet Cadastrado: " + pet);
                    System.out.println();
                }
                }
        } catch (IOException e){
            System.out.println("❗ Impossível abrir o arquivo. ❗");
        }
    }

    public static void salvarPet(Pet pet) {

        String nomeFicheiro = geraNomeFicheiro(pet.getNome(), pet.getApelido());

        Path petsCadastrados = Paths.get("petsCadastrados");
        if(Files.notExists(petsCadastrados)){
            try {
                Files.createDirectory(petsCadastrados);
            } catch (IOException e){
                System.out.println("❗ Algo correu mal ao criar a pasta de pets. ❗");
            }
        }

        Path novoPet = Paths.get(petsCadastrados.toString(), nomeFicheiro.toString());
        if(Files.notExists(novoPet)){
            try {
                Files.createFile(novoPet);
            } catch (IOException e) {
                System.out.println("❗ Algo correu mal ao criar o ficheiro do pet. ❗");
            }
        }

        String petSexo = pet.getSexoPet().toString();
        List<String> petInfo = new ArrayList<>(List.of(
                pet.getNome().concat(" ").concat(pet.getApelido()),
                pet.getTipoPet().toString(),
                pet.getSexoPet().toString(),
                pet.getIdade() + " anos",
                pet.getPeso() + " kg",
                pet.getRaca()
        ));

        if(pet.getEndereco() == null){
          petInfo.add(3, "❗ Endereço não informado. ❗");
        } else {
            petInfo.add(3, pet.getEndereco().toString());
        }

        try {
            Files.write(novoPet, petInfo);
        } catch (IOException e){
            System.out.println("❗ Algo correu mal ao escrever no ficheiro. ❗");
        }
        }

    public static Map<Integer ,Path> procurarPet(){
        Map<Integer, String> criterios = getCriteriosUsuario(); // Pega o indice do critério do usuário e o valor para este critério
        Path petsCadastrados = Paths.get("petsCadastrados");    // Path que armazena a pasta que contém os ficheiros com dados dos pets
        Map<Integer,Path> caminhosComCorrespondecia = new HashMap<>();   // Lista usada para armazenar os pets que correspondem a pesquisa

//      AtomicInteger (pode ser alterado dentro do lambda)
        // Serve apenas para armazenar os indices que serão printados junto a informação do pet
        AtomicInteger i = new AtomicInteger(1);

        try (Stream<Path> ficheiros = Files.walk(petsCadastrados)) {
            ficheiros.filter(Files::isRegularFile).forEach(path -> {
                try {
                    List<String> lines = Files.readAllLines(path);       // lê todas as linhas do ficheiro do pet

                    boolean correspondeAosCriterios = true;

                    for (var entrada : criterios.entrySet()) {
                        int linhaCriterio = entrada.getKey();
                        String valorCriterio = normalizar(entrada.getValue());

                        // Pega a linha correspondente no arquivo do pet (A escolha do usuario começa em 1 mas a lista começa no indice 0 -> indiceEscolha - 1)
                        String valorCriterioFicheiro = normalizar(lines.get(linhaCriterio - 1));

                        // Se NÃO contiver o que o usuário buscou, esse pet já falhou no filtro
                        if (!valorCriterioFicheiro.contains(valorCriterio)) {
                            correspondeAosCriterios = false;
                            break; // Não precisa testar o próximo critério para este arquivo
                        }
                    }

                    // Se passou por todos os critérios selecionados, adiciona-se ao mapa
                    if (correspondeAosCriterios) {
                        // i.getAndIncrement() pega o valor atual e soma 1 para o próximo
                        caminhosComCorrespondecia.put(i.getAndIncrement(), path);
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println();

        if(caminhosComCorrespondecia.isEmpty()){
            System.out.println("❌ Não foram encontradas correspondências para a sua busca.");
        }
        else {
            System.out.println("✅ Foram encontradas as seguintes correspondências:");
            caminhosComCorrespondecia.forEach((index, path) -> {
                try {
                    List<String> conteudoPet = Files.readAllLines(path);  // Para cada caminho com correspondência, converte cada linha em um elemento de uma lista, para que seja mais fácil imprimir na tela
                    System.out.print(index + ". ");
                    conteudoPet.forEach(campo -> {
                                if(conteudoPet.indexOf(campo) == conteudoPet.size()-1) {
                                    if (criterios.containsKey(conteudoPet.indexOf(campo) + 1))
                                        System.out.print("\033[1" + campo + "\033[1m");
                                    System.out.print(campo);
                                }
                                else if(criterios.containsKey(conteudoPet.indexOf(campo) + 1))
                                    System.out.print("\033[1m" + campo + "\033[0m - ");
                                else
                                    System.out.print(campo + " - ");
                            });
                    System.out.print("\n");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }

        System.out.println();

        return caminhosComCorrespondecia;
    }

    public static void alterarDadosPet(){

        Scanner scanner = new Scanner(System.in);
        Path pathParaModificar;

        try {
            pathParaModificar = pathParaAlterar();
        } catch (IllegalArgumentException e){
            System.out.println("❗ O índice indicado não é válido. ❗");
            return;
        }

        int numCamposModificar;

        while(true) {
            System.out.println("Indique quantos campos deseja modificar:");
            numCamposModificar = scanner.nextInt();
            scanner.nextLine();
            if(numCamposModificar < 1 || numCamposModificar > 5) {
                System.out.println("❗ Número de modificações inválidas. Tente novamente. ❗");
                continue;
            }
            break;
        }

        int escolhaCampo = -1;
        String valorCampo = "";
        Map<Integer, String> camposParaModificar = new HashMap<>();  // Listas com os indices no arquivo que devem ser modificados

        while(numCamposModificar > 0) {
            System.out.println("Indique o(s) campo(s) a ser(em) modificado(s)\n" +
                    "1. Nome ou sobrenome.\n" +
                    "2. Endereço\n" +
                    "3. Idade\n" +
                    "4. Peso\n" +
                    "5. Raça");

            escolhaCampo = scanner.nextInt();
            scanner.nextLine();
            if (escolhaCampo < 1 || escolhaCampo > 5)
                System.out.println("❗ A escolha deve ser um número entre 1 e 5. ❗");
            else {
                // pequena aritmética porque os campos de tipo e sexo não são alteráveis e, portanto, não aparecm aqui, mudando os índices
                if(escolhaCampo!=1)
                    escolhaCampo += 2;
                System.out.println("Digite o valor desejado para este campo.");
                valorCampo = scanner.nextLine();
                camposParaModificar.put(escolhaCampo, valorCampo);
                numCamposModificar--;
            }
        }

        List<String> ficheiroSobreescrito = new ArrayList<>();

        try {
            ficheiroSobreescrito = Files.readAllLines(pathParaModificar);

            for (var entry : camposParaModificar.entrySet()) {
                // pequena aritmética com indices porque a escolha do usuário começa em 1 e os índices em 0
                ficheiroSobreescrito.set(entry.getKey() - 1, entry.getValue());
            }
        } catch (IOException e){
            e.printStackTrace();
        }

        try {
            Files.delete(pathParaModificar);
        }
        catch (IOException e){
            e.printStackTrace();
        }

        String[] nomeCompleto = ficheiroSobreescrito.get(0).split("\\s+");
        String nome = nomeCompleto[0];
        String apelido = (nomeCompleto.length > 1) ? nomeCompleto[1] : "NÃO INFORMADO";

        String nomeNovoFicheiro = geraNomeFicheiro(nome, apelido);
        Path pathNovoFicheiro = Paths.get("petsCadastrados", nomeNovoFicheiro);

        try {
            Files.write(pathNovoFicheiro, ficheiroSobreescrito);
        } catch (IOException e){
            e.printStackTrace();
        }

    }

    public static void deletarPet(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Para deletar um pet:");

        Path pathDeletar;

        try {
            pathDeletar = pathParaAlterar();
        } catch (IllegalArgumentException e){
            System.out.println("❗ O índice indicado não é válido. ❗");
            return;
        }

        try {
            int i = -1;
            while(i == -1) {
                System.out.println("Tem certeza que deseja deletar este pet? (Y/N)");

                char escolha;

                try {
                    escolha = scanner.nextLine().toLowerCase().charAt(0);
                } catch (IndexOutOfBoundsException e){
                    System.out.println("❗ A escolha deve ser Y ou N. ❗");
                    continue;
                }

                switch (escolha) {
                    case 'y':
                        i = 1;
                        break;
                    case 'n':
                        System.out.println("Cancelando operação.");
                        return;
                    default:
                        System.out.println("❗ Escolha inválida, tente novamente. ❗");
                        break;
                }
            }
            Files.delete(pathDeletar);
            System.out.println("✅ Pet deletado com sucesso!");
        } catch (IOException e) {
            System.out.println("❗ Algo correu mal ao deletar o pet. ❗");
        }
    }

    public static void listarPets(){
        Path petsCadastrados = Paths.get("petsCadastrados");
        AtomicInteger i = new AtomicInteger(0);
        try {
            Stream<Path> paths = Files.walk(petsCadastrados);
            System.out.println("\uD83D\uDD0E\u200B Pets que correspondem a pesquisa: \n");
            paths.filter(Files::isRegularFile).forEach(path -> {
                try {
                    List<String> lines = Files.readAllLines(path);
                    if(lines.isEmpty())
                        return;
                    System.out.print("• ");
                    lines.forEach(line -> {
                        if(lines.indexOf(line) == lines.size()-1)
                            System.out.print(line);
                        else
                            System.out.print(line + " - ");
                            });
                    i.getAndIncrement();
                    System.out.println();
                } catch (IOException e){
                    e.printStackTrace();
                }
            });
            int j;
            if((j = i.get()) == 0)
                System.out.println("❌ Não existem pets cadastrados.");
        } catch (IOException e){
            e.printStackTrace();
        }
        System.out.println();
    }
}
