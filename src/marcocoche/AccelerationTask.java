/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package marcocoche;

import javafx.concurrent.Task;

public class AccelerationTask extends Task<Void> {

    private final int sleepTime;

    public AccelerationTask(int sleepTime) {
        this.sleepTime = sleepTime;
    }

    @Override
    protected Void call() throws Exception {
        // Simulamos ir de 0 a 200 km/h
        for (int i = 0; i <= 200; i += 2) {
            if (isCancelled()) break;

            // Retraso que simula la velocidad de aceleración (más bajo = más rápido)
            Thread.sleep(sleepTime); 
            
            // Actualizamos la barra de progreso
            updateProgress(i, 200);
            // Actualizamos el mensaje de texto (km/h)
            updateMessage(i + " km/h");
        }
        return null;
    }
}
