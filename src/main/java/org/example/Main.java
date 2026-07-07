package org.example;

import org.example.proxy.ProxyDemo;
import org.example.template.TemplateMethodDemo;

public class Main {
    static void main() {
        IO.println("=== Proxy pattern ===");
        ProxyDemo.main(new String[0]);

        IO.println("");
        IO.println("=== Template Method pattern ===");
        TemplateMethodDemo.main(new String[0]);
    }
}
