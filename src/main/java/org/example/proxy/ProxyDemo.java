package org.example.proxy;

public class ProxyDemo {
    public static void main(String[] args) {
        Image image1 = new ProxyImage("photo1.jpg");
        Image image2 = new ProxyImage("photo2.jpg");

        System.out.println("Proxy created, no image loaded yet.");

        // Real image is loaded from disk only on first display()
        image1.display();
        System.out.println("---");
        image1.display(); // second call: no reload, already cached

        System.out.println("---");
        image2.display();
    }
}
