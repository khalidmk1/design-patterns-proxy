package org.example.template;

public class Coffee extends CaffeineBeverage {

    private final boolean wantsCondiments;

    public Coffee(boolean wantsCondiments) {
        this.wantsCondiments = wantsCondiments;
    }

    @Override
    protected void brew() {
        System.out.println("Dripping coffee through filter");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Adding sugar and milk");
    }

    // Overrides the hook to make condiments optional
    @Override
    protected boolean customerWantsCondiments() {
        return wantsCondiments;
    }
}
