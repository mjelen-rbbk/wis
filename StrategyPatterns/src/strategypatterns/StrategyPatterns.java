/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package strategypatterns;

import strategypatterns.models.Ente;
import strategypatterns.models.implementations.GummiEnte;
import strategypatterns.models.implementations.LockEnte;
import strategypatterns.models.implementations.MoorEnte;
import strategypatterns.models.implementations.StockEnte;

/**
 *
 * @author info
 */
public class StrategyPatterns {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        var enten = new Ente[]{new StockEnte(), new MoorEnte(), new GummiEnte(), new LockEnte()};
        for (var ente : enten) {
            ente.anzeigen();
            ente.schwimmen();
            ente.tuFliegen();
            ente.tuQuacken();

            System.out.println("\n--- Ente Ende ---\n");
        }
    }
}
