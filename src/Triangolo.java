public class Triangolo extends Forma {


    int base;
    int altezza;

    public Triangolo(int base, int altezza){
        super(base,altezza);

    }


    @Override
    public void calcolaArea(int base, int altezza) {
        int area;
        area = (base*altezza)/2;
        System.out.println("Area3: "+area);
    }
}


