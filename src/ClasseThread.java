public class ClasseThread implements Runnable{//classe che implementa Runnable
public void run(){//metodo run
    System.out.println("Il thread è avviato");//stampo un messaggio di avviso dell'avvio del thread
    while (!Thread.interrupted()){
        //continua finche non viene interrotto
    }
    System.out.println("Il thread si è interrotto");//stampo un messaggio di avviso dell'interruzione del thread
}
}
