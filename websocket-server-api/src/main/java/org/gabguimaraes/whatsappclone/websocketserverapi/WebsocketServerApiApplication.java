package org.gabguimaraes.whatsappclone.websocketserverapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
        "org.gabguimaraes.whatsappclone.websocketserverapi",
        "config",
        "controller",
        "model",
        "service"
})
public class WebsocketServerApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebsocketServerApiApplication.class, args);
    }
}
