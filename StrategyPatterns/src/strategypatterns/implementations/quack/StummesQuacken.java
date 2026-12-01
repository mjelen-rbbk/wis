/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategypatterns.implementations.quack;

import strategypatterns.interfaces.QuackVerhalten;

/**
 *
 * @author info
 */
public class StummesQuacken implements QuackVerhalten {

    @Override
    public void quacken() {
        System.out.println("*Stille...*");
    }
}
