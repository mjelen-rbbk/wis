/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategypatterns.implementations.fly;

import strategypatterns.interfaces.FlugVerhalten;

/**
 *
 * @author info
 */
public class FliegenMitFlügeln implements FlugVerhalten {

    @Override
    public void fliegen() {
        System.out.println("Flatter, flatter.");
    }
}
