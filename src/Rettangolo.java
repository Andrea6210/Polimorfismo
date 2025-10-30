public class Rettangolo extends Forma{

    int base;
    int altezza;

    public Rettangolo(int base, int altezza){
        super(base,altezza);

    }


    @Override
    public void calcolaArea(int base, int altezza) {
        int area;
        area = base*altezza;
        System.out.println("Area2: "+area);
    }
}
