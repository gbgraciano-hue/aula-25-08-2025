package app;

public class Hello {
    public static void main(String[] args) {
        Genero g = new Genero(1, "Ação");

        Genero g2 = new Genero(0, "");

        
        System.out.println(g.getNome());
        System.out.println(g2.getId());
    }
}