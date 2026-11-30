package com.example.languageapp.data


import com.example.languageapp.model.Category
import com.example.languageapp.model.Category.*
import com.example.languageapp.model.Language
import com.example.languageapp.model.Language.*
import com.example.languageapp.model.Word

object SeedData {

    val words: List<Word> = buildList {
        // ---------- SPANISH ----------
        add(w(SPANISH, VOCABULARY, "Agua", "Water", "AH-gwah"))
        add(w(SPANISH, VOCABULARY, "Casa", "House", "KAH-sah"))
        add(w(SPANISH, VOCABULARY, "Libro", "Book", "LEE-broh"))
        add(w(SPANISH, PHRASES, "Buenos días", "Good morning", "BWEH-nos DEE-ahs"))
        add(w(SPANISH, PHRASES, "Por favor", "Please", "por fah-BOR"))
        add(w(SPANISH, PHRASES, "Muchas gracias", "Thank you very much", "MOO-chas GRAH-see-ahs"))
        add(w(SPANISH, SENTENCES, "Me llamo Ali.", "My name is Ali.", "meh YAH-moh AH-lee"))
        add(w(SPANISH, SENTENCES, "¿Dónde está el baño?", "Where is the bathroom?", "DON-deh es-TAH el BAH-nyoh"))
        add(w(SPANISH, SENTENCES, "Quiero aprender español.", "I want to learn Spanish.", "KYEH-roh ah-prehn-DEHR es-pah-NYOL"))
        add(w(SPANISH, GRAMMAR, "Yo soy", "I am", "yoh soy", "Yo soy estudiante."))
        add(w(SPANISH, GRAMMAR, "Tú eres", "You are (informal)", "too EH-res", "Tú eres amable."))
        add(w(SPANISH, GRAMMAR, "Nosotros hablamos", "We speak", "noh-SOH-tros ah-BLAH-mos", "Nosotros hablamos inglés."))

        // ---------- FRENCH ----------
        add(w(FRENCH, VOCABULARY, "Eau", "Water", "oh"))
        add(w(FRENCH, VOCABULARY, "Maison", "House", "meh-ZOHN"))
        add(w(FRENCH, VOCABULARY, "Livre", "Book", "LEE-vruh"))
        add(w(FRENCH, PHRASES, "Bonjour", "Hello / Good day", "bohn-ZHOOR"))
        add(w(FRENCH, PHRASES, "S'il vous plaît", "Please", "seel voo PLEH"))
        add(w(FRENCH, PHRASES, "Merci beaucoup", "Thank you very much", "mehr-SEE boh-KOO"))
        add(w(FRENCH, SENTENCES, "Je m'appelle Ali.", "My name is Ali.", "zhuh mah-PEL AH-lee"))
        add(w(FRENCH, SENTENCES, "Où sont les toilettes ?", "Where are the toilets?", "oo sohn lay twah-LEHT"))
        add(w(FRENCH, SENTENCES, "J'apprends le français.", "I am learning French.", "zhah-PRAHN luh frahn-SEH"))
        add(w(FRENCH, GRAMMAR, "Je suis", "I am", "zhuh swee", "Je suis étudiant."))
        add(w(FRENCH, GRAMMAR, "Tu es", "You are (informal)", "tew eh", "Tu es gentil."))
        add(w(FRENCH, GRAMMAR, "Nous parlons", "We speak", "noo par-LOHN", "Nous parlons anglais."))

        // ---------- GERMAN ----------
        add(w(GERMAN, VOCABULARY, "Wasser", "Water", "VAH-ser"))
        add(w(GERMAN, VOCABULARY, "Haus", "House", "hows"))
        add(w(GERMAN, VOCABULARY, "Buch", "Book", "bookh"))
        add(w(GERMAN, PHRASES, "Guten Morgen", "Good morning", "GOO-ten MOR-gen"))
        add(w(GERMAN, PHRASES, "Bitte", "Please", "BIT-uh"))
        add(w(GERMAN, PHRASES, "Danke schön", "Thank you very much", "DAHN-kuh shern"))
        add(w(GERMAN, SENTENCES, "Ich heiße Ali.", "My name is Ali.", "ikh HY-suh AH-lee"))
        add(w(GERMAN, SENTENCES, "Wo ist die Toilette?", "Where is the toilet?", "voh ist dee toh-ah-LEH-tuh"))
        add(w(GERMAN, SENTENCES, "Ich lerne Deutsch.", "I am learning German.", "ikh LEHR-nuh doytsh"))
        add(w(GERMAN, GRAMMAR, "Ich bin", "I am", "ikh bin", "Ich bin Student."))
        add(w(GERMAN, GRAMMAR, "Du bist", "You are (informal)", "doo bist", "Du bist nett."))
        add(w(GERMAN, GRAMMAR, "Wir sprechen", "We speak", "veer SHPREH-khen", "Wir sprechen Englisch."))
    }

    private fun w(
        lang: Language,
        cat: Category,
        original: String,
        translation: String,
        pronunciation: String,
        example: String = ""
    ) = Word(
        id = "${lang.name}_${cat.name}_$original".lowercase().replace(Regex("[^a-z0-9]+"), "_"),
        language = lang,
        category = cat,
        original = original,
        translation = translation,
        pronunciation = pronunciation,
        example = example
    )
}