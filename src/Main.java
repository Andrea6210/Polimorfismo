public class Main{
    public static void main(String[]args) {
        Forma forma = new Forma(3,3);
        Rettangolo rettangolo = new Rettangolo(4,5);
        Triangolo triangolo = new Triangolo(12,3);

        forma.calcolaArea(forma.getBase(),forma.getAltezza());
        rettangolo.calcolaArea(rettangolo.getBase(), rettangolo.getAltezza());
        triangolo.calcolaArea(triangolo.getBase(),triangolo.getAltezza());

    }
}