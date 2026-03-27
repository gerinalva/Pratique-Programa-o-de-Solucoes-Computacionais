package sistemaeventos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaEventos {

    private List<Evento> eventos = new ArrayList<>();
    private int proximoId = 1;
    private int proximoUsuarioId = 1;

    public void carregarEventos() {
        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader("events.data"))) {

            String linha;

            while ((linha = reader.readLine()) != null) {

                String[] partes = linha.split(";");

                Evento e = new Evento();

                e.setId(Integer.parseInt(partes[0]));
                e.setNome(partes[1]);
                e.setEndereco(partes[2]);
                e.setCategoria(partes[3]);
                e.setDataHora(LocalDateTime.parse(partes[4]));
                e.setDescricao(partes[5]);

                eventos.add(e);

                if (e.getId() >= proximoId) {
                    proximoId = e.getId() + 1;
                }
            }

            System.out.println("Eventos carregados!");

        } catch (Exception e) {
            System.out.println("Nenhum arquivo encontrado, começando vazio.");
        }
    }

    public void salvarEventos() {
        try (java.io.BufferedWriter writer = new java.io.BufferedWriter(new java.io.FileWriter("events.data"))) {

            for (Evento e : eventos) {
                String linha = e.getId() + ";" +
                        e.getNome() + ";" +
                        e.getEndereco() + ";" +
                        e.getCategoria() + ";" +
                        e.getDataHora() + ";" +
                        e.getDescricao();

                writer.write(linha);
                writer.newLine();
            }

            System.out.println("Eventos salvos com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro ao salvar eventos.");
        }
    }

    public Usuario cadastrarUsuario(String nome, String email, String cidade) {
        return new Usuario(proximoUsuarioId++, nome, email, cidade);
    }

    public void cadastrarEvento(Scanner sc) {
        Evento evento = new Evento();

        evento.setId(proximoId++);

        System.out.print("Nome do Evento: ");
        evento.setNome(sc.nextLine());

        System.out.print("Endereço: ");
        evento.setEndereco(sc.nextLine());

        System.out.print("Categoria: ");
        evento.setCategoria(sc.nextLine());

        System.out.print("Data (dia/mes/ano - ano com 4 dígitos, ex: 25/03/2026): ");
        String data = sc.nextLine();

        System.out.print("Hora (hora:minuto - ex: 20:30): ");
        String hora = sc.nextLine();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        evento.setDataHora(LocalDateTime.parse(data + " " + hora, formatter));

        System.out.print("Descrição: ");
        evento.setDescricao(sc.nextLine());

        eventos.add(evento);
        System.out.println("Evento cadastrado com sucesso!");
    }

    public void listarEventos() {
        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento cadastrado.");
            return;
        }

        eventos.sort((e1, e2) -> e1.getDataHora().compareTo(e2.getDataHora()));

        for (Evento e : eventos) {
            System.out.println(e);
        }
    }

    public void confirmarPresenca(Usuario usuario, Scanner sc) {
        listarEventos();

        System.out.print("Digite o ID do evento: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Evento e : eventos) {
            if (e.getId() == id) {

                if (!e.getParticipantes().contains(usuario.getId())) {
                    e.getParticipantes().add(usuario.getId());
                    System.out.println("Presença confirmada!");
                } else {
                    System.out.println("Você já confirmou presença nesse evento.");
                }
                return;
            }
        }

        System.out.println("Evento não encontrado!");
    }

    public void cancelarPresenca(Usuario usuario, Scanner sc) {
        listarEventosUsuario(usuario);

        System.out.print("Digite o ID do evento para cancelar: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Evento e : eventos) {
            if (e.getId() == id) {

                if (e.getParticipantes().contains(usuario.getId())) {
                    e.getParticipantes().remove((Integer) usuario.getId());
                    System.out.println("Presença cancelada!");
                } else {
                    System.out.println("Você não está nesse evento.");
                }
                return;
            }
        }

        System.out.println("Evento não encontrado!");
    }

    public void listarEventosUsuario(Usuario usuario) {
        boolean encontrou = false;

        for (Evento e : eventos) {
            if (e.getParticipantes().contains(usuario.getId())) {
                System.out.println(e);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Você não está inscrito em nenhum evento.");
        }
    }
}