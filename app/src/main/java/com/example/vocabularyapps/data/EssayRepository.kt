package com.example.vocabularyapps.data

data class EssayItem(
    val id: Int,
    val level: String, // A1, A2, B1, B2, C1, C2
    val titleSpanish: String,
    val titleEnglish: String,
    val contentSpanish: String,
    val contentEnglish: String
)

object EssayRepository {
    val levels = listOf("All", "A1", "A2", "B1", "B2", "C1", "C2")

    val essayList: List<EssayItem> = listOf(
        // A1 Level
        EssayItem(
            id = 1,
            level = "A1",
            titleSpanish = "Mi Día a Día",
            titleEnglish = "My Daily Routine",
            contentSpanish = "Hola. Me llamo Carlos. Me despierto a las siete de la mañana. Desayuno pan con café y luego voy a trabajar en autobús. Por la tarde, regreso a casa, cocino la cena y leo un libro antes de dormir. Me gusta mucho mi rutina diaria.",
            contentEnglish = "Hello. My name is Carlos. I wake up at seven in the morning. I have bread with coffee for breakfast and then I go to work by bus. In the afternoon, I return home, cook dinner, and read a book before sleeping. I really like my daily routine."
        ),
        EssayItem(
            id = 2,
            level = "A1",
            titleSpanish = "Mi Familia y Amigos",
            titleEnglish = "My Family and Friends",
            contentSpanish = "Tengo una familia pequeña pero muy feliz. Mi madre es maestra y mi padre es ingeniero. Tengo un hermano menor que estudia en la universidad. Los fines de semana paseamos juntos por el parque y comemos helado.",
            contentEnglish = "I have a small but very happy family. My mother is a teacher and my father is an engineer. I have a younger brother who studies at the university. On weekends, we walk together in the park and eat ice cream."
        ),

        // A2 Level
        EssayItem(
            id = 3,
            level = "A2",
            titleSpanish = "Un Viaje Inolvidable",
            titleEnglish = "An Unforgettable Trip",
            contentSpanish = "El verano pasado viajé a Barcelona con mis mejores amigos. Visitamos la Sagrada Familia, caminamos por las hermosas playas y probamos deliciosas tapas en el Barrio Gótico. El clima estuvo maravilloso durante toda la semana.",
            contentEnglish = "Last summer I traveled to Barcelona with my best friends. We visited the Sagrada Familia, walked along the beautiful beaches, and tried delicious tapas in the Gothic Quarter. The weather was wonderful all week."
        ),
        EssayItem(
            id = 4,
            level = "A2",
            titleSpanish = "Mi Comida Favorita",
            titleEnglish = "My Favorite Food",
            contentSpanish = "Me encanta cocinar platos tradicionales. Mi especialidad es la paella española. Lleva arroz, pollo, mariscos frescos, azafrán y verduras. Siempre la preparo cuando invito a cenar a mis seres queridos.",
            contentEnglish = "I love cooking traditional dishes. My specialty is Spanish paella. It has rice, chicken, fresh seafood, saffron, and vegetables. I always prepare it when I invite my loved ones to dinner."
        ),

        // B1 Level
        EssayItem(
            id = 5,
            level = "B1",
            titleSpanish = "Los Beneficios del Deporte",
            titleEnglish = "The Benefits of Sports",
            contentSpanish = "Practicar deporte regularmente es fundamental para mantener una vida saludable. No solo mejora nuestra condición física cardiovascular, sino que también reduce considerablemente el estrés diario y fomenta la disciplina personal.",
            contentEnglish = "Practicing sports regularly is fundamental to maintaining a healthy life. It not only improves our cardiovascular physical condition, but also considerably reduces daily stress and fosters personal discipline."
        ),
        EssayItem(
            id = 6,
            level = "B1",
            titleSpanish = "La Importancia de Leer",
            titleEnglish = "The Importance of Reading",
            contentSpanish = "La lectura abre puertas a nuevos mundos y perspectivas. A través de los libros estimulamos nuestra imaginación, enriquecemos nuestro vocabulario y desarrollamos una capacidad crítica ante los problemas del mundo moderno.",
            contentEnglish = "Reading opens doors to new worlds and perspectives. Through books we stimulate our imagination, enrich our vocabulary, and develop a critical capacity regarding the problems of the modern world."
        ),

        // B2 Level
        EssayItem(
            id = 7,
            level = "B2",
            titleSpanish = "El Impacto de la Tecnología",
            titleEnglish = "The Impact of Technology",
            contentSpanish = "La revolución digital ha transformado radicalmente nuestra forma de interactuar, trabajar y aprender. Si bien la conectividad global ofrece oportunidades sin precedentes, también plantea desafíos complejos en términos de privacidad y ciberseguridad.",
            contentEnglish = "The digital revolution has radically transformed how we interact, work, and learn. While global connectivity offers unprecedented opportunities, it also poses complex challenges in terms of privacy and cybersecurity."
        ),
        EssayItem(
            id = 8,
            level = "B2",
            titleSpanish = "El Desafío del Cambio Climático",
            titleEnglish = "The Climate Change Challenge",
            contentSpanish = "El cambio climático representa una amenaza existencial para nuestro planeta. Es imperativo que los gobiernos y los ciudadanos adopten medidas urgentes de sostenibilidad, impulsando energías renovables y reduciendo la huella de carbono.",
            contentEnglish = "Climate change represents an existential threat to our planet. It is imperative that governments and citizens adopt urgent sustainability measures, promoting renewable energies and reducing the carbon footprint."
        ),

        // C1 Level
        EssayItem(
            id = 9,
            level = "C1",
            titleSpanish = "La Globalización y la Diversidad Cultural",
            titleEnglish = "Globalization and Cultural Diversity",
            contentSpanish = "La globalización económica y cultural genera un escenario paradójico. Por un lado, propicia la interconexión planetaria; por otro, amenaza con homogeneizar las identidades locales, diluyendo tradiciones milenarias que constituyen el patrimonio inmaterial de la humanidad.",
            contentEnglish = "Economic and cultural globalization generates a paradoxical scenario. On one hand, it fosters planetary interconnection; on the other, it threatens to homogenize local identities, diluting millenary traditions that constitute humanity's intangible heritage."
        ),
        EssayItem(
            id = 10,
            level = "C1",
            titleSpanish = "Inteligencia Artificial y el Futuro Laboral",
            titleEnglish = "Artificial Intelligence and the Future of Work",
            contentSpanish = "La irrupción de la inteligencia artificial generativa redefine los paradigmas tradicionales del mercado laboral. Lejos de ser una mera automatización de tareas rutinarias, exige una reinvención educativa centrada en la creatividad, el pensamiento crítico y la adaptabilidad cognitiva.",
            contentEnglish = "The emergence of generative artificial intelligence redefines traditional labor market paradigms. Far from being a mere automation of routine tasks, it demands an educational reinvention centered on creativity, critical thinking, and cognitive adaptability."
        ),

        // C2 Level
        EssayItem(
            id = 11,
            level = "C2",
            titleSpanish = "La Filosofía del Absurdo",
            titleEnglish = "The Philosophy of the Absurd",
            contentSpanish = "En el vasto tapiz del pensamiento existencialista, la confrontación entre el anhelo humano de sentido y la aparente indiferencia del cosmos configura la esencia del absurdo. Lejos del nihilismo paralizador, Albert Camus postula una revuelta lúcida, donde la conciencia de nuestra condición trágica se erige como el cimiento de una libertad inquebrantable.",
            contentEnglish = "In the vast tapestry of existentialist thought, the confrontation between the human yearning for meaning and the apparent indifference of the cosmos shapes the essence of the absurd. Far from paralyzing nihilism, Albert Camus postulates a lucid revolt, where the consciousness of our tragic condition stands as the foundation of unshakeable freedom."
        ),
        EssayItem(
            id = 12,
            level = "C2",
            titleSpanish = "Epistemología y Complejidad",
            titleEnglish = "Epistemology and Complexity",
            contentSpanish = "El pensamiento complejo de Edgar Morin nos convoca a superar el reduccionismo metodológico cartesiano. En un universo tejido de interretroacciones, el conocimiento pertinente no debe fragmentar la realidad, sino articularla multidimensionalmente, reconociendo que la incertidumbre no es la negación del saber, sino su condición dialéctica ineludible.",
            contentEnglish = "Edgar Morin's complex thought calls us to overcome Cartesian methodological reductionism. In a universe woven of inter-interactions, pertinent knowledge must not fragment reality, but articulate it multidimensionally, recognizing that uncertainty is not the negation of knowledge, but its inescapable dialectical condition."
        )
    )
}
