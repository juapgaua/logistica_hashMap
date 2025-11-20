import java.util.HashMap;
import java.util.Map;

public class SistemaLogistica {

    // Mapa que associa o nome da rota ao objeto rota
    private Map<String, Rota> mapaRotas = new HashMap<>();

    // Mapa que associa endereço -> nome da rota
    private Map<String, String> mapaEnderecos = new HashMap<>();

    // -------------------------- ROTAS --------------------------

    public void cadastrarRota(String nome, int tempo, String condicoes, int atrasos) {
        Rota rota = new Rota(nome, tempo, condicoes, atrasos);
        mapaRotas.put(nome, rota);
        System.out.println("Rota cadastrada com sucesso!");
    }

    public Rota buscarRota(String nomeRota) {
        return mapaRotas.get(nomeRota); 
    }

    public void listarRotas() {
        if (mapaRotas.isEmpty()) {
            System.out.println("Nenhuma rota cadastrada.");
            return;
        }

        for (Rota rota : mapaRotas.values()) {
            System.out.println(rota);
        }
    }

    public Rota rotaMaisRapida() {
        if (mapaRotas.isEmpty()) return null;

        Rota maisRapida = null;

        for (Rota r : mapaRotas.values()) {
            if (maisRapida == null || r.getTempoEstimado() < maisRapida.getTempoEstimado()) {
                maisRapida = r;
            }
        }

        return maisRapida;
    }

    // -------------------------- ENDEREÇOS --------------------------

    public void cadastrarEndereco(String endereco, String rota) {
        if (!mapaRotas.containsKey(rota)) {
            System.out.println("Erro: essa rota não existe!");
            return;
        }

        mapaEnderecos.put(endereco, rota);
        System.out.println("Endereço cadastrado e vinculado à rota!");
    }

    public void listarEnderecos() {
        if (mapaEnderecos.isEmpty()) {
            System.out.println("Nenhum endereço cadastrado.");
            return;
        }

        for (String endereco : mapaEnderecos.keySet()) {
            String rota = mapaEnderecos.get(endereco);
            System.out.println(endereco + " -> " + rota);
        }
    }

    public Rota rotaDoEndereco(String endereco) {
        String nomeRota = mapaEnderecos.get(endereco);
        return mapaRotas.get(nomeRota);
    }
}
