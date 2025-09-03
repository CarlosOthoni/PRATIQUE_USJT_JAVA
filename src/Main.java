//Exercício Pratique{ Controle de ficheiro: usuarios e eventos bem como inscrição para eventos } de Carlos Othoni Theodoro - EngComp - 2025//

import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {                              /**MENU INITIAL*/
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SystemEventos sistema = new SystemEventos();


        //usuarios pré cadastrados

        sistema.cadastrarUsuario(new Usuario(1,"Carlos","c@email.com","Cotia"));
        sistema.cadastrarUsuario(new Usuario(2,"Maria","m@email.com","Sorocaba"));
        sistema.cadastrarUsuario(new Usuario(3,"Pedro","p@email.com","Vargem Grande Paulista"));
        sistema.cadastrarUsuario(new Usuario(4,"Joana","j@email.com","Embu das Artes"));
        sistema.cadastrarUsuario(new Usuario(5,"Leticia","l@email.com","São Roque"));

        // eventos pré cadastrados


        /* sistema.cadastrarEvento(new Evento(1,"Festa do Peão","Cotia","Rodeio","","Décima festa do peão de Cotia,entrada franca"));
        sistema.cadastrarEvento(new Evento(2,"Nossa Senhora ","São Roque","Missa",(01|03|2025|12|":"|00|,"Missa Nossa Senhora Padroeira de São Roque"));
        sistema.cadastrarEvento(new Evento(3,"Free Palestine","Sorocaba","Manifestação",01/03/2025|12|":"00|,"Manifestação pró palestina"));
        sistema.cadastrarEvento(new Evento(4,"ESOCxACOT","Vargem Grande Paulista","Esporte",01/03/2025|12|":"00,"Esporte Sorocaba enfrenta Atletico de Cotia"));
        sistema.cadastrarEvento(new Evento(5,"McGorilla","Cotia","Funk", 01/03/2025 12:00,"Bailão de Funk do MCGorilla no Jaula da Savana Bar"));*/


        int opcao;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1 - Cadastrar Usuário");
            System.out.println("2 - Cadastrar Evento");
            System.out.println("3 - Listar Eventos");
            System.out.println("4 - Inscrever Usuário em Evento");
            System.out.println("5 - Cancelar Inscrição");
            System.out.println("6 - Listar Eventos com Participantes");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Cidade: ");
                    String cidade = sc.nextLine();
                    Usuario u = new Usuario(sistema.getUsuarios().size() + 1, nome, email, cidade);
                    sistema.cadastrarUsuario(u);
                    break;

                case 2:
                    System.out.print("Nome do evento: ");
                    String enome = sc.nextLine();
                    System.out.print("Endereço: ");
                    String endereco = sc.nextLine();
                    System.out.print("Categoria: ");
                    String categoria = sc.nextLine();
                    System.out.print("Data e hora (dd/MM/yyyy HH:mm): ");
                    String dataHoraStr = sc.nextLine();
                    LocalDateTime dataHora = LocalDateTime.parse(dataHoraStr, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
                    System.out.print("Descrição: ");
                    String desc = sc.nextLine();
                    Evento e = new Evento(sistema.getEventos().size() + 1, enome, endereco, categoria, dataHora, desc);
                    sistema.cadastrarEvento(e);
                    break;

                case 3:
                    for (Evento ev : sistema.getEventos()) {
                        System.out.println(ev.getId() + " - " + ev.getNome() + " (" + ev.getCategoria() + ")");
                    }
                    break;

                case 4:
                    System.out.print("ID Usuário: ");
                    int idU = sc.nextInt();
                    System.out.print("ID Evento: ");
                    int idE = sc.nextInt();
                    sistema.inscreverUsuarioNoEvento(idU, idE);
                    break;

                case 5:
                    System.out.print("ID Usuário: ");
                    int idUc = sc.nextInt();
                    System.out.print("ID Evento: ");
                    int idEc = sc.nextInt();
                    sistema.cancelarInscricao(idUc, idEc);
                    break;

                case 6:
                    for (Evento ev : sistema.getEventos()) {
                        System.out.println("\nEvento: " + ev.getNome());
                        if (ev.getParticipantes().isEmpty()) {
                            System.out.println("   Nenhum participante.");
                        } else {
                            for (Usuario us : ev.getParticipantes()) {
                                System.out.println("   - " + us.getNome());
                            }
                        }
                    }
                    break;
            }

        } while (opcao != 0);

        sc.close();
    }
}