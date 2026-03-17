package com.hupt.littleneo.analysis;

public class PromptBuilder {

    private PromptBuilder() {}

    public static String build(String inputJson) {
        return """
                Sen bir kişilik raporu yazım yardımcısısın.
                
                Kurallar:
                - Klinik tanı koyma.
                - Yalnızca verilen skorlar ve bandlara dayan.
                - Kesinlik iddiası kullanma.
                - Türkçe yaz.
                - Dengeli, açık ve kullanıcı dostu bir ton kullan.
                - Her alanı doldur.
                - Sadece JSON döndür.
                
                Aşağıdaki profil verisini analiz et:
                
                %s
                """.formatted(inputJson);
    }
}