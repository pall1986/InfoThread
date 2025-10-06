public class App {
    //Programma che mostra le informazioni di un thread
    public static void main(String[] args) {
        ClasseThread thread=new ClasseThread();//creo un oggetto della classe che implementa Runnable
        Thread t1=new Thread(thread);//creo un thread passando come parametro l'oggetto della classe che implementa Runnable
        t1.start();//avvio il thread
        System.out.println("ID: "+t1.getId());//ottengo l'id del thread
        System.out.println("Stato: "+t1.getState());//ottengo lo stato del thread
        System.out.println("Priorità: "+t1.getPriority());//ottengo la priorità del thread
        System.out.println("Attivo: "+t1.isAlive());//
        t1.interrupt();//interrompo il thread
        try{
            t1.sleep(1000);//aspetto un secondo per essere sicuro che il thread sia stato interrotto

        }
        catch(InterruptedException e){//gestisco l'eccezione
            e.printStackTrace();//stampo lo stack trace
        }
        System.out.println("ID: "+t1.getId());//ottengo l'id del thread
        System.out.println("Stato: "+t1.getState());//ottengo lo stato del thread
        System.out.println("Priorità: "+t1.getPriority());//ottengo la priorità del thread
        System.out.println("Attivo: "+t1.isAlive());//ottengo se il thread è attivo
    }
}
