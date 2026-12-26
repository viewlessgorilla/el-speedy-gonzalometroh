/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 4ainfo25
 */
public class ChronoTrigger {
        @Override
        public void run(){
            while (TimerJFrame.TIMER_ATTIVO){            
                TimerJFrame.secondi++;
                int min = TimerJFrame.secondi / 60;
                String minStr = (min < 10) ? "0" + min : ""+min; 
                int sec = TimerJFrame.secondi % 60;
                String secStr = (sec < 10) ? "0" + sec : ""+sec; 
                cronoTextField.setText(minStr + ":" + secStr);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ex) {                
            }
        }
    }
}
