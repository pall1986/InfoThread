public class App {
    //Programma che mostra le informazioni di un thread
    public static void main(String[] args) {
        ClasseThread thread=new ClasseThread();//creo un oggetto della classe che implementa Runnable
        Thread t1=new Thread(thread);//creo un thread passando come parametro l'oggetto della classe che implementa Runnable
        t1.start();//avvio il thread
        System.out.println("ID: "+t1.getId());//ottengo l'id del thread
        System.out.println("Stato: "+t1.getState());//ottengo lo stato del thread
        System.out.println("Priorità: "+t1.getPriority());//ottengo la priorità del thread. Di default è 5 ma può essere modificata con il metodo setPriority(int newPriority) MIN_PRIORITY=1, NORM_PRIORITY=5, MAX_PRIORITY=10
        System.out.println("Attivo: "+t1.isAlive());//
        t1.interrupt();//interrompo il thread
        try{
            t1.sleep(1000);//aspetto un secondo per essere sicuro che il thread sia stato interrotto
//sleep è un metodo statico quindi lo chiamo con il nome della classe. Ha il compito di mettere in pausa il thread corrente per un certo periodo di tempo.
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
