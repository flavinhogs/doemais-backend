
package br.com.doemais;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatusController {

    @GetMapping("/api/status")
    public String verificarStatus() {
        return "Doe+ backend está funcionando!";
    }
}
