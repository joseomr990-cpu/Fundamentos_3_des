package grafos;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
public class grafoListas{
    ArrayList<Nodos> nodos;
    public grafoListas(String texto){
        creaListaVertices(texto);
        agregaAristas(texto);
    }
    private void creaListaVertices(String texto){
        String[] lineas = texto.split("\\R");
        nodos = new ArrayList<>();
        for (String linea : lineas) {
            String arista = linea.trim();
            if (arista.startsWith("{")) {
                arista = arista.substring(1).trim();
            }
             int etiqueta = arista.indexOf('[');
            if (etiqueta >= 0) {
                arista = arista.substring(0, etiqueta);
            }
            String[] extremos = arista.split("--", 2);
            if (extremos.length == 2) {
                agregarVertice(extremos[0].trim());
                agregarVertice(extremos[1].trim());
            }
        }
    }
     private void agregarVertice(String nombre) {
        for (Nodos nodo : nodos) {
            if (nodo.getNombre().equals(nombre)) {
                return; // El vértice ya existe
            }
        }
        nodos.add(new Nodos(nombre));
    }
    public void display() {
        for (Nodos nodo : nodos) {
            nodo.display();
        }
    }
      private void agregaAristas(String texto) {
        String[] lineas = texto.split("\\R");
        for (String linea : lineas) {
            String arista = linea.trim();
            if (arista.startsWith("{")) {
                arista = arista.substring(1).trim();
            }
            int etiqueta = arista.indexOf('[');
            int peso = 0;
            if (etiqueta >= 0) {
                String pesoStr = arista.substring(etiqueta + 7, arista.indexOf(']', etiqueta));
                pesoStr = pesoStr.replace("\"", "").trim();                                             
                try {
                    peso = Integer.parseInt(pesoStr.trim());
                } catch (NumberFormatException e) {
                    System.out.println("Error al convertir el peso a entero: " + pesoStr);
                }
                arista = arista.substring(0, etiqueta);
            }
            String[] extremos = arista.split("--", 2);
            if (extremos.length == 2) {
                Nodos nodo1 = new Nodos(extremos[0].trim());
                Nodos nodo2 = new Nodos(extremos[1].trim());
                if (nodo1 != null && nodo2 != null) {
                    agregarAdyacente(nodo1, nodo2, peso);
                    agregarAdyacente(nodo2, nodo1, peso); // Para grafos no dirigidos
                }
            }   
        }
      }
       private void agregarAdyacente(Nodos nodoOrigen, Nodos nodoDestino, int peso) {
        for (Nodos n : nodos) {
            if (n.getNombre().equals(nodoOrigen.getNombre())) {
                n.agregarAdyacente(nodoDestino, peso);
                return;
            }
        }
    }
       
       private Nodos obtenerNodoPorNombre(String nombre) {
           for (Nodos nodo : nodos) {
               if (nodo.getNombre().equals(nombre)) {
                   return nodo;
               }
           }
           return null; //Retorna null si no se encuentra el nodo
       }  
        public void DFS(String verticeInicial, String VerticeFinal){
        int numVertices = nodos.size();
        boolean[] visitado = new boolean[numVertices];
        Nodos nodoInicial = obtenerNodoPorNombre(verticeInicial);
        Nodos nodoFinal = obtenerNodoPorNombre(VerticeFinal);

        if (nodoInicial == null || nodoFinal == null) {
            System.out.println("Uno o ambos vértices no existen en el grafo.");
            return;
        }
        for(Nodos n : nodos) n.setVisitado(false);
        
        System.out.println("Recorrido DFS desde " + verticeInicial + " hasta " + VerticeFinal + ":");
        Stack<Nodos> stack = new java.util.Stack<>();
        stack.push(nodoInicial);
        while (!stack.isEmpty()) {
            Nodos nodoActual = stack.pop();
            if (!nodoActual.isVisitado()) {
                nodoActual.setVisitado(true);
                System.out.print(nodoActual.getNombre() + " ");
                if (nodoActual.getNombre().equals(nodoFinal.getNombre())) {
                    System.out.println("\nSe ha alcanzado el vértice final.");
                    return; 
                }
            }
            // Agregar vecinos no visitados al stack
            for (Nodos vecino : nodoActual.getAdyacentes()) {
                if (!vecino.isVisitado()) {
                    stack.push(vecino);
                }
            }
        }
    }
        
         private void imprimirCamino(Map<String, String> padre, String inicio, String fin) {
        java.util.LinkedList<String> camino = new java.util.LinkedList<>();
        String actual = fin;
        while (actual != null) {
            camino.addFirst(actual);
            actual = padre.get(actual);
        }
        if (!camino.getFirst().equals(inicio)) {
            System.out.println("No existe camino entre " + inicio + " y " + fin);
            return;
        }
        System.out.println("Camino: " + String.join(" -> ", camino));
    }

    public void BFS(String verticeInicial, String verticeFinal) {
        if (obtenerNodoPorNombre(verticeInicial) == null || obtenerNodoPorNombre(verticeFinal) == null) {
            System.out.println("Uno o ambos vértices no existen en el grafo.");
            return;
        }
        Set<String> visitados = new HashSet<>();
        Map<String, String> padre = new HashMap<>();
        Queue<String> cola = new LinkedList<>();

        cola.add(verticeInicial);
        visitados.add(verticeInicial);
        padre.put(verticeInicial, null);

        System.out.println("Recorrido BFS desde " + verticeInicial + " hasta " + verticeFinal + ":");
        while (!cola.isEmpty()) {
            String actual = cola.poll();
            System.out.print(actual + " ");

            if (actual.equals(verticeFinal)) {
                System.out.println("\nSe ha alcanzado el vértice final.");
                imprimirCamino(padre, verticeInicial, verticeFinal);
                return;
            }
            Nodos nodoActual = obtenerNodoPorNombre(actual);
            for (Nodos vecino : nodoActual.getAdyacentes()) {
                String nombreVecino = vecino.getNombre();
                if (!visitados.contains(nombreVecino)) {
                    visitados.add(nombreVecino);
                    padre.put(nombreVecino, actual);
                    cola.add(nombreVecino);
                }
            }
        }
        System.out.println("\nNo se alcanzó el vértice final.");
    }

    public void caminoMasCorto(String verticeInicial, String verticeFinal) {
        if (obtenerNodoPorNombre(verticeInicial) == null || obtenerNodoPorNombre(verticeFinal) == null) {
            System.out.println("Uno o ambos vértices no existen en el grafo.");
            return;
        }
        Map<String, Integer> distancia = new HashMap<>();
        Map<String, String> padre = new HashMap<>();
        Set<String> definitivos = new HashSet<>();

        for (Nodos n : nodos) {
            distancia.put(n.getNombre(), Integer.MAX_VALUE);
        }
        distancia.put(verticeInicial, 0);
        padre.put(verticeInicial, null);

        while (true) {
            String actual = null;
            int menor = Integer.MAX_VALUE;
            for (Nodos n : nodos) {
                String nombre = n.getNombre();
                if (!definitivos.contains(nombre) && distancia.get(nombre) < menor) {
                    menor = distancia.get(nombre);
                    actual = nombre;
                }
            }
            if (actual == null) break;
            if (actual.equals(verticeFinal)) break;
            definitivos.add(actual);

            Nodos nodoActual = obtenerNodoPorNombre(actual);
            for (Nodos vecino : nodoActual.getAdyacentes()) {
                String nombreVecino = vecino.getNombre();
                if (definitivos.contains(nombreVecino)) continue;
                int peso = vecino.getPeso();
                int nuevaDist = distancia.get(actual) + peso;
                if (nuevaDist < distancia.get(nombreVecino)) {
                    distancia.put(nombreVecino, nuevaDist);
                    padre.put(nombreVecino, actual);
                }
            }
        }

        if (distancia.get(verticeFinal) == Integer.MAX_VALUE) {
            System.out.println("No existe camino entre " + verticeInicial + " y " + verticeFinal);
            return;
        }
        System.out.println("Camino más corto (Dijkstra) de " + verticeInicial + " a " + verticeFinal + ":");
        imprimirCamino(padre, verticeInicial, verticeFinal);
        System.out.println("Costo total: " + distancia.get(verticeFinal));
    }

}




