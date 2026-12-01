/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategypatterns.models.implementations;

import strategypatterns.implementations.fly.FliegtGarNicht;
import strategypatterns.implementations.quack.Quacken;
import strategypatterns.implementations.quack.Quietschen;
import strategypatterns.models.Ente;

/**
 *
 * @author info
 */
public class GummiEnte extends Ente {

    public GummiEnte() {
        setFlugVerhalten(new FliegtGarNicht());
        setQuackVerhalten(new Quietschen());
    }
    
    @Override
    public void anzeigen() {
        System.out.println("Ich bin eine GummiEnte.");
    }
}
