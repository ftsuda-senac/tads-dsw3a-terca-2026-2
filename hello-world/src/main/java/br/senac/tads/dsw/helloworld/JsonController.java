package br.senac.tads.dsw.helloworld;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
public class JsonController {

    @GetMapping
    public String gerarJson() {
        GeradorJson objGerador = new GeradorJson();
        String json = objGerador.gerarJson();
        return json;
    }

}
