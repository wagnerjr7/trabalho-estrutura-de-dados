import java.util.ArrayList;
import java.util.List;


class Pilha<T> {
    private ArrayList<T> elementos = new ArrayList<>();

    // Adiciona um elemento na pilha
    public void empilhar(T elemento) {
        elementos.add(elemento);
    }

    
    public T desempilhar() {
        if (elementos.isEmpty()) {
            return null;
        }
        return elementos.remove(elementos.size() - 1);
    }

    
    public void mostrar() {
        System.out.println(elementos);
    }
}

public class Main {

   
    public static void mostrarNumeros(List<? extends Number> numeros) {
        for (Number numero : numeros) {
            System.out.println(numero);
        }
    }

    public static void main(String[] args) {
        
        Pilha<String> nomes = new Pilha<>();
        nomes.empilhar("Wagner");
        nomes.empilhar("Marcos");

        System.out.println("Pilha de nomes:");
        nomes.mostrar();

        
        Pilha<Integer> numeros = new Pilha<>();
        numeros.empilhar(10);
        numeros.empilhar(20);

        System.out.println("Pilha de numeros:");
        numeros.mostrar();

        System.out.println("Elemento removido:");
        System.out.println(numeros.desempilhar());

        
        List<Integer> valores = new ArrayList<>();
        valores.add(5);
        valores.add(15);
        valores.add(25);

        System.out.println("Exemplo de wildcard:");
        mostrarNumeros(valores);
    }
}
