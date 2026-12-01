public class employe {
    private String nom ;
    private double salaire ;

    public employe( String nom , double salaire){
        this.nom = nom;
        this.salaire=salaire;
    }

    public String getNom(){
        return nom ; 
    }
    public void setNom(String nom){
        this.nom = nom ; 
    }

    public double getSalaire(){
        return salaire ;
    }
    public void  setSalaire(double salaire){
        this.salaire=salaire;
    }

    public double claculSlaire(){
        return salaire  ;

    }
    public void afficherInfo(){
        System.out.println("employee name is :" + nom);
        System.out.println("he got every month :" + salaire);

    }








}
