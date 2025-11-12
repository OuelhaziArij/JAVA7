package TP7;
public class AssietteRonde extends Assiette {
    private double rayon;
    public AssietteRonde(int annee, double rayon) {
        super(annee);
        this.rayon = rayon;
    }
    public int ValeurUstensile(){
        return super.ValeurUstensile();
    }
    public double surface(){
        return 3.14*rayon*rayon;
    }
}