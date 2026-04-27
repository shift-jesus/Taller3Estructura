import java.util.*;

public class TallerArboles {

    public static void main(String[] args) {
        System.out.println("=== TALLER 3 - ÁRBOLES ===\n");

        // Nivel 1
        System.out.println("--- Nivel 1: Conceptos Básicos ---");
        detectiveDeGrafos();
        bosquesYComponentes();

        // Nivel 2
        System.out.println("\n--- Nivel 2: Análisis de Árboles Dirigidos ---");
        anatomiaDelArbol();

        // Nivel 3
        System.out.println("\n--- Nivel 3: Niveles, Altura y Equilibrio ---");
        medidorDeAltura();

        // Nivel 4
        System.out.println("\n--- Nivel 4: Construcción y Desafío Lógico ---");
        arquitectoDeArboles();
        problemaAplicacionFinal();
    }


    static void detectiveDeGrafos() {
        System.out.println("1. El Detective de Grafos:");
        int[][] casos = {{12, 11}, {8, 8}, {5, 3}};
        for (int i = 0; i < casos.length; i++) {
            int v = casos[i][0];
            int a = casos[i][1];
            if (a == v - 1) {
                System.out.println("   Caso " + (char)('A' + i) + ": Puede ser árbol (|A| = |V| - 1)");
            } else {
                if (a >= v) {
                    System.out.println("   Caso " + (char)('A' + i) + ": NO es árbol (sobran aristas, probable ciclo)");
                } else {
                    System.out.println("   Caso " + (char)('A' + i) + ": NO es árbol (faltan aristas, no es conexo)");
                }
            }
        }
        System.out.println();
    }

    static void bosquesYComponentes() {
        int vertices = 20;
        int aristas = 15;
        int componentes = vertices - aristas;
        System.out.println("2. Bosques y Componentes:");
        System.out.println("   Vértices: " + vertices + ", Aristas: " + aristas);
        System.out.println("   Componentes conexas: " + componentes);
    }


    static class Nodo {
        String nombre;
        List<Nodo> hijos = new ArrayList<>();
        Nodo padre;

        Nodo(String nombre) { this.nombre = nombre; }

        void agregarHijo(Nodo hijo) {
            hijos.add(hijo);
            hijo.padre = this;
        }
    }

    static void anatomiaDelArbol() {
        Nodo R = new Nodo("R");
        Nodo A = new Nodo("A");
        Nodo B = new Nodo("B");
        Nodo C = new Nodo("C");
        Nodo D = new Nodo("D");
        Nodo E = new Nodo("E");
        Nodo F = new Nodo("F");

        R.agregarHijo(A);
        R.agregarHijo(B);
        A.agregarHijo(C);
        A.agregarHijo(D);
        B.agregarHijo(E);
        D.agregarHijo(F);

        Set<Nodo> hojas = new HashSet<>();
        Set<Nodo> internos = new HashSet<>();
        List<List<Nodo>> todasRamas = new ArrayList<>();
        obtenerRamas(R, new ArrayList<>(), todasRamas);

        for (Nodo nodo : Arrays.asList(R, A, B, C, D, E, F)) {
            if (nodo.hijos.isEmpty()) hojas.add(nodo);
            else internos.add(nodo);
        }

        System.out.println("3. Anatomía del Árbol:");
        System.out.println("   Hojas: " + hojas.stream().map(n -> n.nombre).toList());
        System.out.println("   Vértices internos: " + internos.stream().map(n -> n.nombre).toList());

        List<Nodo> ramaLarga = null;
        int maxLen = 0;
        for (List<Nodo> rama : todasRamas) {
            if (rama.size() > maxLen) {
                maxLen = rama.size();
                ramaLarga = rama;
            }
        }
        System.out.print("   Rama de mayor longitud (" + (maxLen - 1) + " aristas): ");
        for (Nodo n : ramaLarga) System.out.print(n.nombre + " ");
        System.out.println();

        System.out.println("   Hermanos:");
        Map<Nodo, List<Nodo>> padres = new HashMap<>();
        for (Nodo nodo : Arrays.asList(R, A, B, C, D, E, F)) {
            if (nodo.padre != null) {
                padres.computeIfAbsent(nodo.padre, k -> new ArrayList<>()).add(nodo);
            }
        }
        for (Map.Entry<Nodo, List<Nodo>> entry : padres.entrySet()) {
            if (entry.getValue().size() > 1) {
                System.out.print("      Hijos de " + entry.getKey().nombre + ": ");
                for (Nodo n : entry.getValue()) System.out.print(n.nombre + " ");
                System.out.println();
            }
        }
    }

    static void obtenerRamas(Nodo actual, List<Nodo> actualRama, List<List<Nodo>> todasRamas) {
        List<Nodo> nuevaRama = new ArrayList<>(actualRama);
        nuevaRama.add(actual);
        if (actual.hijos.isEmpty()) {
            todasRamas.add(nuevaRama);
        } else {
            for (Nodo hijo : actual.hijos) {
                obtenerRamas(hijo, nuevaRama, todasRamas);
            }
        }
    }


    static void medidorDeAltura() {
        Nodo R = new Nodo("R");
        Nodo A = new Nodo("A");
        Nodo B = new Nodo("B");
        Nodo C = new Nodo("C");
        Nodo D = new Nodo("D");
        Nodo E = new Nodo("E");
        Nodo F = new Nodo("F");

        R.agregarHijo(A);
        R.agregarHijo(B);
        A.agregarHijo(C);
        A.agregarHijo(D);
        B.agregarHijo(E);
        D.agregarHijo(F);

        Map<Nodo, Integer> nivel = new HashMap<>();
        calcularNiveles(R, 0, nivel);

        int altura = 0;
        for (int niv : nivel.values()) altura = Math.max(altura, niv);

        System.out.println("4. El Medidor de Altura:");
        System.out.print("   Niveles: ");
        for (Map.Entry<Nodo, Integer> e : nivel.entrySet()) {
            System.out.print(e.getKey().nombre + ":" + e.getValue() + " ");
        }
        System.out.println("\n   Altura (h) = " + altura);

        Set<Integer> nivelesHojas = new HashSet<>();
        for (Nodo nodo : nivel.keySet()) {
            if (nodo.hijos.isEmpty()) nivelesHojas.add(nivel.get(nodo));
        }
        boolean balanceado = nivelesHojas.stream().allMatch(n -> n == altura || n == altura - 1);
        System.out.println("   ¿Balanceado? " + (balanceado ? "Sí" : "No"));
        System.out.println("   Justificación: Las hojas están en niveles " + nivelesHojas + ", altura=" + altura);
    }

    static void calcularNiveles(Nodo nodo, int niv, Map<Nodo, Integer> mapa) {
        mapa.put(nodo, niv);
        for (Nodo hijo : nodo.hijos) {
            calcularNiveles(hijo, niv + 1, mapa);
        }
    }


    static void arquitectoDeArboles() {
        System.out.println("6. El Arquitecto de Árboles:");


        System.out.println("   Reto A: Árbol binario regular altura 3 NO pleno");
        System.out.println("      R -> A, B");
        System.out.println("      A -> C, D");
        System.out.println("      B -> E, F");
        System.out.println("      C -> G, H   (G y H hojas en nivel 3)");
        System.out.println("      D -> I       (I hoja en nivel 3)");
        System.out.println("      E, F hojas en nivel 2 ← ¡Aquí hojas en nivel 2, no todas en nivel 3! No pleno");
        System.out.println("      (Altura máxima = 3, pero hojas en nivel 2 y 3)");

        System.out.println("\n   Reto B: Árbol ternario altura 2 balanceado NO regular");
        System.out.println("      Raíz con 3 hijos (A, B, C) → ternario");
        System.out.println("      A tiene 2 hijos (A1, A2)");
        System.out.println("      B tiene 1 hijo (B1)");
        System.out.println("      C tiene 3 hijos (C1, C2, C3)");
        System.out.println("      Todos los hijos están en nivel 2 (hojas) → hojas en h y h-1 (h=2) → balanceado");
        System.out.println("      NO regular porque B tiene 1 hijo, A tiene 2, C tiene 3");
    }

    static void problemaAplicacionFinal() {
        System.out.println("\n7. Problema de Aplicación Final:");
        System.out.println("   Árbol binario pleno de altura 4:");
        System.out.println("   - Altura h = 4 significa nivel máximo de hojas = 4 (raíz nivel 0)");
        System.out.println("   - En árbol binario pleno: cada nodo interno tiene 2 hijos hasta el nivel h-1");
        System.out.println("   - Número de hojas = 2^h = 2^4 = " + (int)Math.pow(2, 4));
        System.out.println("   - Número total de vértices = 2^(h+1) - 1 = 2^5 - 1 = " + (int)(Math.pow(2, 5) - 1));
        System.out.println("   Respuesta: Hojas = 16, Total vértices = 31");
    }
}
