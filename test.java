public class test {
    public static void main(String[] args ){
        employe e1 = new employe("ahmd",1000);
        manager m1 = new manager("semi" , 2000, 500);
        dev d1 = new dev("ali",1500,50);

        employe[] group = {e1,m1,d1};
        for(int i = 0 ; i < group.length ; i++){
            System.out.println("Nom : " + group[i].getNom());
            System.out.println("Salaire final :" + group[i].claculSlaire());
            System.out.println();
        }




    }
}
