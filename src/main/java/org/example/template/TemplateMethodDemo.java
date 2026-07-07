package org.example.template;

public class TemplateMethodDemo {
    public static void main(String[] args) {
        System.out.println("Making tea...");
        CaffeineBeverage tea = new Tea();
        tea.prepareRecipe();

        System.out.println("---");

        System.out.println("Making coffee without condiments...");
        CaffeineBeverage coffee = new Coffee(false);
        coffee.prepareRecipe();
    }
}
