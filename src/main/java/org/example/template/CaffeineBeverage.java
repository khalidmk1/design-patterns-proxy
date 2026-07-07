package org.example.template;

// AbstractClass: defines the skeleton of the algorithm (template method)
public abstract class CaffeineBeverage {

    // The template method: fixed sequence, cannot be overridden by subclasses
    public final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        if (customerWantsCondiments()) {
            addCondiments();
        }
    }

    private void boilWater() {
        System.out.println("Boiling water");
    }

    private void pourInCup() {
        System.out.println("Pouring into cup");
    }

    // Steps subclasses must implement
    protected abstract void brew();

    protected abstract void addCondiments();

    // Hook: subclasses may override, but don't have to
    protected boolean customerWantsCondiments() {
        return true;
    }
}
