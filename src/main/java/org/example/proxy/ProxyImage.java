package org.example.proxy;

// Proxy: controls access to the RealSubject and adds lazy loading
public class ProxyImage implements Image {

    private final String fileName;
    private RealImage realImage; // created only when actually needed

    public ProxyImage(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(fileName);
        }
        realImage.display();
    }
}
