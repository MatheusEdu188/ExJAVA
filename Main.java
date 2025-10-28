public class Main {

    public static void main(String[] args){
        Guerreiro g1 = new Guerreiro(50, "carlos");
        Guerreiro g2 = new Guerreiro(55, "carls");


        g1.lutar(g2);

        System.out.println("\nProxima\n");

        g1.Recursivo(g2);

        g1.alimentar();

        System.out.println(g1.toString());
    }
}