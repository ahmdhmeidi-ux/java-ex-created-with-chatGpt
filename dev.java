public class dev extends employe {
    private int heuresSupplementaires ;

    public dev(String nom , double salaire , int heuresSupplementaires){
        super(nom, salaire);
        this.heuresSupplementaires = heuresSupplementaires ;

    }
    public int getHeursep(){
        return heuresSupplementaires ;
    }
    public void setHeursep(int heuresSupplementaires){
        this.heuresSupplementaires=heuresSupplementaires;
    }
    @Override
    public double claculSlaire(){
        return super.claculSlaire() + (heuresSupplementaires * 15) ;
    }




}
