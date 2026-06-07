package org.example.gamezone.entities;

import org.example.gamezone.interfaces.Displayable;
import org.example.gamezone.interfaces.Sellable;

public class PhysicalVideogame extends VideoGame implements Sellable, Displayable{

    private String condition;
    private String distributor;

    public PhysicalVideogame(String title, double price, String platform, int stock, String genre, String condition, String distributor) {
        super(title, price, platform, stock, genre);
        this.condition = condition;
        this.distributor = distributor;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getDistributor() {
        return distributor;
    }

    public void setDistributor(String distributor) {
        this.distributor = distributor;
    }

    @Override
    public double calculateFinalPrice() {
        if (condition.equalsIgnoreCase("usado")) {
            return price * 0.75;
        }
        return price;
    }

    @Override
    public double sell(int qty) {
        return calculateFinalPrice() * qty;
    }

    @Override
    public String getDisplayInfo() { return toString(); }

    @Override
    public Object[] toTableRow() {
        return new Object[]{title, price, platform, stock, genre, condition, distributor, "Physical"};
    }

    @Override
    public String toString() {
        return super.toString() + " | Condition: " + condition + " | Distributor: " + distributor;
    }

}
