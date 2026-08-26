package br.senac.tads.dsw.helloworld;

public class GeradorJson {

    public String gerarJson() {
        // return "{" +
        //     "    \"nome\": \"JSON do Java\"," +
        //     "    \"valor\": 998877," +
        //     "    \"propriedades\": [" +
        //     "        \"Java\"," +
        //     "        \"Spring Boot\"," +
        //     "        \"VS Code\"" +
        //     "     ]" +
        //     "}";
        return """
            {
                "nome": "JSON do Java",
                "valor": 998877,
                "propriedades": [
                    "Java",
                    "Spring Boot",
                    "VS Code"
                ]
            }
            """;
    }

    public static void main(String[] args) {
        GeradorJson objGerador = new GeradorJson();
        String json = objGerador.gerarJson();
        System.out.println("JSON GERADO: " + json);
    }



}
