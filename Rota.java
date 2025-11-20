public class Rota {

    private String nome;
    private int tempoEstimado; // em minutos
    private String condicoesVia;
    private int historicoAtrasos; // em minutos

    public Rota(String nome, int tempoEstimado, String condicoesVia, int historicoAtrasos) {
        this.nome = nome;
        this.tempoEstimado = tempoEstimado;
        this.condicoesVia = condicoesVia;
        this.historicoAtrasos = historicoAtrasos;
    }

    public String getNome() {
        return nome;
    }

    public int getTempoEstimado() {
        return tempoEstimado;
    }

    public String getCondicoesVia() {
        return condicoesVia;
    }

    public int getHistoricoAtrasos() {
        return historicoAtrasos;
    }

    @Override
    public String toString() {
        return "Rota: " + nome +
               " | Tempo estimado: " + tempoEstimado + " min" +
               " | Condições da via: " + condicoesVia +
               " | Atrasos históricos: +" + historicoAtrasos + " min";
    }
}
