public class Main {
    public static void main(String[] args){
        Classe_Mae[] classes = new Classe_Mae[]{new Classe_Filha1(), new Classe_Filha2(), new Classe_Mae()};

        for (Classe_Mae classe: classes) {
            classe.metodo1();
        }

        System.out.println("");

        for (Classe_Mae classe: classes) {
            classe.metodo2();
        }

        System.out.println();

        Classe_Filha2 classeFilha2 = new Classe_Filha2();
        classeFilha2.metodo2();

    }
}