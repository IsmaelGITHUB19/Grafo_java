import java.util.*;
public class Grafo {
    private Map<String, List<Aresta>> adj = new HashMap<>();
    
    public void adicionarVertice(String nome) {
        adj.putIfAbsent(nome, new ArrayList<>());
     }
     public void adicionarAresta(String origem, String destino, int peso){
        adj.get(origem).add(new Aresta(destino, peso));
     }
     
     public Map<String, List<Aresta>> getAdjcencia(){
        return adj;
     }
}
