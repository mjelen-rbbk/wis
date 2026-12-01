/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategypatterns.models;

import strategypatterns.interfaces.FlugVerhalten;
import strategypatterns.interfaces.QuackVerhalten;

/**
 *
 * @author info
 */
public abstract class Ente {
    private FlugVerhalten flugVerhalten;
    private QuackVerhalten quackVerhalten;
    
    public void schwimmen() {
        System.out.println("Schwimm, schwimm");
    }
    
    public abstract void anzeigen();
    
    public void tuQuacken() {
        quackVerhalten.quacken();
    }
    
    public void tuFliegen() {
        flugVerhalten.fliegen();
    }
    
    public void setQuackVerhalten(QuackVerhalten quackVerhalten) {
        this.quackVerhalten = quackVerhalten;
    }
    
    public void setFlugVerhalten(FlugVerhalten flugVerhalten) {
        this.flugVerhalten = flugVerhalten;
    }
}
