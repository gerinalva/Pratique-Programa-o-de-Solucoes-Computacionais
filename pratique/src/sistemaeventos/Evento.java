package sistemaeventos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Evento {

    private int id;
    private String nome;
    private String endereco;
    private String categoria;
    private LocalDateTime dataHora;
    private String descricao;
    private List<Integer> participantes = new ArrayList<>();

    public boolean estaOcorrendo() {
        LocalDateTime agora = LocalDateTime.now();
        return agora.isAfter(dataHora) && agora.isBefore(dataHora.plusHours(2));
    }

    public boolean jaOcorreu() {
        return LocalDateTime.now().isAfter(dataHora.plusHours(2));
    }

    @Override
    public String toString() {

        String status;

        if (estaOcorrendo())
            status = "OCORRENDO AGORA";
        else if (jaOcorreu())
            status = "FINALIZADO";
        else
            status = "EM BREVE";

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        return "\nID: " + id +
               "\nNome: " + nome +
               "\nEndereço: " + endereco +
               "\nCategoria: " + categoria +
               "\nData: " + dataHora.format(formatter) +
               "\nStatus: " + status +
               "\nParticipantes: " + participantes.size() +
               "\nDescrição: " + descricao +
               "\n-----------------------------";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public List<Integer> getParticipantes() { return participantes; }
}