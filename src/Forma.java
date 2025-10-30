public class Forma {
    int base;
    int altezza;

    public Forma(int base,int altezza){
        this.base=base;
        this.altezza=altezza;
    }

    public int getBase(){
        return base;
    }
    public int getAltezza(){
        return altezza;
    }

    public void setAltezza(int altezza) {
        this.altezza = altezza;
    }

    public void setBase(int base) {
        this.base = base;
    }

    public void calcolaArea(int base, int altezza){
        int area;
        area=base*altezza;
        System.out.println(""+area);
    }
}
