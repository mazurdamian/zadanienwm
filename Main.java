public class Main {
    public static void main(String[] args) {
        Figura kolo = new Kolo(5);
        Figura prostokat = new Prostokat(4, 6);

        kolo.wyswietlInfo();
        System.out.println("Pole koła: " + kolo.obliczPole());
        System.out.println("Obwód koła: " + kolo.obliczObwod());

        System.out.println();

        prostokat.wyswietlInfo();
        System.out.println("Pole prostokąta: " + prostokat.obliczPole());
        System.out.println("Obwód prostokąta: " + prostokat.obliczObwod());
    }
}
