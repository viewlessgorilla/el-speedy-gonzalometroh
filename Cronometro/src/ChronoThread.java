/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author viewlessgorilla
 */

import javax.swing.JTextPane;

public class ChronoThread extends Thread{
    
    private javax.swing.JTextPane tempo;
    
    public ChronoThread(JTextPane tempo){
        this.tempo = tempo;
    }
    
    @Override
    public void run(){
        while (FinestraCronometro.TIMER_ATTIVO){
            FinestraCronometro.secondi++;
            int min = FinestraCronometro.secondi / 60;
            String minStr = (min < 10) ? "0" + min : " "+min;
            int sec = FinestraCronometro.secondi % 60;
            String secStr = (sec < 10) ? "0" + sec : " "+sec;
            tempo.setText(minStr + ":" + secStr);
            try{
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                
            }
        }
    }
    
    
}
