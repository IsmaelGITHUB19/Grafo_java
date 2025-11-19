public class Main {
     public static void main(String [] ags){
        Grafo g = new Grafo();
        g.adicionarVertice("Paraná");
        g.adicionarVertice("São Paulo");
        g.adicionarVertice("Rio de janeiro");

        g.adicionarAresta("Paraná", "São Paulo", 10);
        g.adicionarAresta("Paraná", "Rio de janeiro", 15);
        g.adicionarAresta("São Paulo", "Rio de janeiro", 5);
        g.adicionarAresta("São Paulo", "Paraná", 10);
        g.adicionarAresta("Rio de janeiro", "São Paulo", 5);


        for(String v : g.getAdjcencia().keySet()){
            System.out.println( v + "-->" );
            for(Aresta a : g.getAdjcencia().get(v)){
                System.out.print("[" + a.getDestino() + ", " + a.getPeso() + "] ");
            }
            System.out.println();
        }

     }
}
