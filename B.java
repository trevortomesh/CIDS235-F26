public class B extends Letter{

    public final void m(){
        System.out.println("This cannot be overriden!!!");
    }

    @Override
    public void printLetter(String newLetter){
        System.out.println(newLetter);
    } 
    
}
