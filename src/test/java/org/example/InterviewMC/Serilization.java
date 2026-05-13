package org.example.InterviewMC;

public class Serilization {

    public static void main(String[] args) {
        String json= "{\n" +
                "  \"dashboard\": {\n" +
                "    \"purchaseAmount\": 910,\n" +
                "    \"website\": \"saksham.hudiya@mastercard.com\"\n" +
                "  },\n" +
                "  \"courses\": [\n" +
                "    {\n" +
                "      \"title\": \"Selenium Python\",\n" +
                "      \"price\": 50,\n" +
                "      \"copies\": 6,\n" +
                "      \"details\": {\n" +
                "        \"site\": \"\n" +
                "      }\n" +
                "    },\n" +
                "    {\n" +
                "      \"title\": \"Cypress\",\n" +
                "      \"price\": 40,\n" +
                "      \"copies\": 4\n" +
                "    },\n" +
                "    {\n" +
                "      \"title\": \"RPA\",\n" +
                "      \"price\": 45,\n" +
                "      \"copies\": 10\n" +
                "    }\n" +
                "  ]\n" +
                "}";
        ObjectMapper objMap = new ObjectMapper();
        objMap.write(json , new File("src/resources/a.json"));


        ObjectMapper objMap1 = new ObjectMapper();
        objMap.readValue(json, User.class);
    }
}
