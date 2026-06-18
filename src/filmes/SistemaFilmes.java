package filmes;
import java.util.ArrayList;
import java.util.Scanner;
public class SistemaFilmes {
    public static void cadastrarFilmes (ArrayList <String> filmes, ArrayList <Integer> minutosDuracao, Scanner scanner) {
            System.out.println("Digite o nome do filme: ");
            String film = scanner.nextLine();
            System.out.println("Digite a duração: ");
            int duracao = scanner.nextInt();
            scanner.nextLine();
            if (duracao > 0) {
                filmes.add(film);
                minutosDuracao.add(duracao);
            }
        }
    public static void mostrarFilmes(ArrayList <String> filmes, ArrayList <Integer> minutosDuracao) {
        for (int i = 0; i < filmes.size(); i++) {
            System.out.println("Filme: " + filmes.get(i) + " Duração: " + minutosDuracao.get(i));
        }
    }
    public static void filmmaiorDuracao (ArrayList <String> filmes, ArrayList <Integer> minutosDuracao) {
        int maiorDuracao = minutosDuracao.get(0);
        String tituloMaior = filmes.get(0);
        for (int i = 0; i < minutosDuracao.size(); i++) {
            if (maiorDuracao < minutosDuracao.get(i)) {
                maiorDuracao = minutosDuracao.get(i);
                tituloMaior = filmes.get(i);
            }
        }
        System.out.println("Filme: " + tituloMaior + "| Duração: " + maiorDuracao);
    }
    public static void filmmenorDuracao (ArrayList <String> filmes, ArrayList <Integer> minutosDuracao) {
        int menorDuracao = minutosDuracao.get(0);
        String tituloMenor = filmes.get(0);
        for (int i = 0; i < minutosDuracao.size(); i++) {
            if (menorDuracao > minutosDuracao.get(i)) {
                menorDuracao = minutosDuracao.get(i);
                tituloMenor = filmes.get(i);
            }
        }
        System.out.println("Filme: " + tituloMenor + "| Duração: " + menorDuracao);
    }
    public static void mediaDuracaoFilme(ArrayList <Integer> minutosDuracao) {
        double media = 0;
        double soma = 0;
        for (int i = 0; i < minutosDuracao.size(); i++) {
            soma += minutosDuracao.get(i);
        }
        media = soma/ minutosDuracao.size();
        System.out.println("Média de tempo: " + media + " minutos.");
    }
    public static void buscarFilme(ArrayList <String> filmes, ArrayList <Integer> minutosDuracao, Scanner scanner) {
        System.out.println("Digite o nome do filme desejado: ");
        String film = scanner.nextLine();
        boolean encontrou = false;
        for (int i = 0; i < filmes.size(); i++) {
            if (filmes.get(i).equals(film)) {
                encontrou = true;
                System.out.println("Filme: " + filmes.get(i) + " | Duração: " + minutosDuracao.get(i) + " min");
            }
        }
        if (!encontrou) {
            System.out.println("Filme não encontrado.");
        }
    }
    public static void alterarFilme(ArrayList <String> filmes, ArrayList <Integer> minutosDuracao, Scanner scanner) {
        System.out.println("Digite o índice desejado: ");
        int indice = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Digite o novo filme: ");
        String novoFilm = scanner.nextLine();
        System.out.println("Digite a duração: ");
        int duracao = scanner.nextInt();
        if (indice >= 0 && indice < filmes.size()) {
            filmes.set(indice, novoFilm);
            minutosDuracao.set(indice, duracao);
        } else {
            System.out.println("Índice inválido. Tente novamente.");
        }
    }
    public static void removerFilme(ArrayList <String> filmes, ArrayList <Integer> minutosDuracao, Scanner scanner) {
        System.out.println("Digite o índice a ser removido: ");
        int index = scanner.nextInt();
        scanner.nextLine();
        if (index >= 0 && index < filmes.size()) {
            filmes.remove(index);
            minutosDuracao.remove(index);
        } else {
            System.out.println("Indice inválido.");
        }
    }
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList <String> filmes = new ArrayList<>();
        ArrayList <Integer> minutosDuracao = new ArrayList<>();
        boolean sist = true;
        while(sist) {
            System.out.println("=== MENU ===");
            System.out.println("Digite 1 para cadastrar filmes");
            System.out.println("Digite 2 para mostrar filmes e duração");
            System.out.println("Digite 3 para visualizar o filme de maior duração");
            System.out.println("Digite 4 para visualizar o filme de menor duração");
            System.out.println("Digite 5 para verificar a média de duração de todos os filmes");
            System.out.println("Digite 6 para buscar um filme");
            System.out.println("Digite 7 para alterar filme");
            System.out.println("Digite 8 para remover filme");
            System.out.println("Digite 9 para encerrar o sistema");
            System.out.println("Digite sua opção: ");
            int op = scanner.nextInt();
            scanner.nextLine();
            switch (op) {
                case 1:
                    cadastrarFilmes(filmes, minutosDuracao, scanner);
                    System.out.println("Dados cadastrados.");
                    break;
                case 2:
                    mostrarFilmes(filmes, minutosDuracao);
                    break;
                case 3:
                    filmmaiorDuracao(filmes, minutosDuracao);
                    break;
                case 4:
                    filmmenorDuracao(filmes, minutosDuracao);
                    break;
                case 5:
                    mediaDuracaoFilme(minutosDuracao);
                    break;
                case 6:
                    buscarFilme(filmes, minutosDuracao, scanner);
                    break;
                case 7:
                    alterarFilme(filmes, minutosDuracao, scanner);
                    break;
                case 8:
                    removerFilme(filmes, minutosDuracao, scanner);
                    break;
                case 9:
                    sist = false;
            }
        }

    }
}