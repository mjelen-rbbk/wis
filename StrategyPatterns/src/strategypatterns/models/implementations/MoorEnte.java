/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategypatterns.models.implementations;

import strategypatterns.implementations.fly.FliegenMitFlügeln;
import strategypatterns.implementations.fly.FliegtGarNicht;
import strategypatterns.implementations.quack.Quacken;
import strategypatterns.models.Ente;

/**
 *
 * @author info
 */
public class MoorEnte extends Ente {

    public MoorEnte() {
        setFlugVerhalten(new FliegenMitFlügeln());
        setQuackVerhalten(new Quacken());
    }
    
    @Override
    public void anzeigen() {
        System.out.println("Ich bin eine MoorEnte.");
    }
}
