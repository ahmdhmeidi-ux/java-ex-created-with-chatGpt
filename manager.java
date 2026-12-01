public class manager extends employe {
    private double prime ;

    public manager(String nom , double salaire ,double prime){
        super(nom , salaire);
        this.prime =prime ;
    }
    public double getPrime(){
        return prime;
    }
    public void setPrime(double prime){
        if (prime < 0) {
            System.out.println("error");}
        else{
            this.prime = prime ;
        }
    }

    @Override 
    public double claculSlaire(){
        return super.claculSlaire() + prime  ;
    }
    
}
