package com.example.vocabularyapps.data

data class EssayItem(
    val id: Int,
    val level: String, // A2, B1
    val titleSpanish: String,
    val titleEnglish: String,
    val contentSpanish: String,
    val contentEnglish: String
)

object EssayRepository {
    val levels = listOf("All", "A2", "B1")

    val essayList: List<EssayItem> = listOf(
        // ==================== A2 LEVEL (10 ESSAYS) ====================

        // Essay 1 (A2) - Daily Routine & Schedule
        EssayItem(
            id = 1,
            level = "A2",
            titleSpanish = "Mi Rutina Diaria y Horarios",
            titleEnglish = "My Daily Routine and Schedule",
            contentSpanish = "Todos los días me despierto a las siete de la mañana. Me lavo la cara, me cepillo los dientes y preparo un desayuno nutritivo con café y tostadas. Salgo a trabajar a las ocho en autobús. Por la tarde regreso a casa, limpio mi habitación y cocino una cena rica antes de descansar.",
            contentEnglish = "Every day I wake up at seven in the morning. I wash my face, brush my teeth, and prepare a nutritious breakfast with coffee and toast. I leave for work at eight by bus. In the afternoon I return home, clean my room, and cook a delicious dinner before resting."
        ),
        // Essay 2 (A2) - Family Description
        EssayItem(
            id = 2,
            level = "A2",
            titleSpanish = "Mi Familia y Mis Seres Queridos",
            titleEnglish = "My Family and Loved Ones",
            contentSpanish = "Tengo una familia pequeña pero muy feliz y unida. Vivo con mis padres y mi hermana menor. Mi padre trabaja en una oficina y mi madre es maestra. Los fines de semana nos gusta pasear juntos por el parque y comer helado en las tardes de sol.",
            contentEnglish = "I have a small but very happy and close family. I live with my parents and my younger sister. My father works in an office and my mother is a teacher. On weekends we like to walk together in the park and eat ice cream on sunny afternoons."
        ),
        // Essay 3 (A2) - Favorite Hobbies
        EssayItem(
            id = 3,
            level = "A2",
            titleSpanish = "Mis Pasatiempos y Tiempo Libre",
            titleEnglish = "My Hobbies and Free Time",
            contentSpanish = "En mi tiempo libre me encanta escuchar música y tocar la guitarra. Practico unos treinta minutos todos los días en mi habitación. También me gusta leer libros interesantes y caminar por el campo con mi perro los sábados por la mañana.",
            contentEnglish = "In my free time I love listening to music and playing the guitar. I practice about thirty minutes every day in my room. I also like reading interesting books and walking in the countryside with my dog on Saturday mornings."
        ),
        // Essay 4 (A2) - Unforgettable Trip
        EssayItem(
            id = 4,
            level = "A2",
            titleSpanish = "Un Viaje Inolvidable a la Playa",
            titleEnglish = "An Unforgettable Trip to the Beach",
            contentSpanish = "El verano pasado viajé a la costa con mis mejores amigos. Nos quedamos en un hotel bonito cerca del mar. Durante el día nadamos en las olas limpias y tomamos el sol. Por la noche probamos mariscos frescos en un restaurante tradicional frente al agua.",
            contentEnglish = "Last summer I traveled to the coast with my best friends. We stayed at a nice hotel near the sea. During the day we swam in the clean waves and sunbathed. At night we tried fresh seafood at a traditional waterfront restaurant."
        ),
        // Essay 5 (A2) - Favorite Traditional Food
        EssayItem(
            id = 5,
            level = "A2",
            titleSpanish = "Mi Comida Tradicional Favorita",
            titleEnglish = "My Favorite Traditional Food",
            contentSpanish = "Mi comida favorita es la paella tradicional española. Es un plato delicioso que lleva arroz, verduras frescas, pollo y azafrán. Mi abuela me enseñó a prepararla siguiendo la receta familiar. Siempre la cocinamos cuando tenemos una reunión especial.",
            contentEnglish = "My favorite food is traditional Spanish paella. It is a delicious dish with rice, fresh vegetables, chicken, and saffron. My grandmother taught me how to prepare it following the family recipe. We always cook it when we have a special gathering."
        ),
        // Essay 6 (A2) - My Hometown
        EssayItem(
            id = 6,
            level = "A2",
            titleSpanish = "La Ciudad Donde Vivo",
            titleEnglish = "The City Where I Live",
            contentSpanish = "Vivo en una ciudad hermosa y tranquila rodeada de colinas verdes. El centro histórico tiene calles antiguas con tiendas locales y plazas llenas de flores de colores. El transporte es conveniente y los habitantes siempre ayudan alegremente a los visitantes.",
            contentEnglish = "I live in a beautiful and quiet city surrounded by green hills. The historic center has old streets with local shops and squares full of colorful flowers. Transportation is convenient and residents always cheerfully help visitors."
        ),
        // Essay 7 (A2) - Celebrating Holidays
        EssayItem(
            id = 7,
            level = "A2",
            titleSpanish = "Cómo Celebramos las Fiestas",
            titleEnglish = "How We Celebrate Holidays",
            contentSpanish = "Las fiestas anuales en mi país son momentos de mucha alegría. Decoramos la casa con luces brillantes y cocinamos postres dulces tradicionales. Toda la familia se reúne en la mesa para cenar, compartir historias bonitas y cantar juntos.",
            contentEnglish = "Annual holidays in my country are moments of great joy. We decorate the house with bright lights and cook sweet traditional desserts. The whole family gathers at the table to have dinner, share nice stories, and sing together."
        ),
        // Essay 8 (A2) - Ideal Home
        EssayItem(
            id = 8,
            level = "A2",
            titleSpanish = "Mi Casa y Hogar Ideal",
            titleEnglish = "My Ideal House and Home",
            contentSpanish = "Mi casa ideal es luminosa, cómoda y acogedora. Quisiera ventanas grandes que dejen entrar la luz del sol por la mañana y un pequeño jardín con plantas de menta. La cocina debe ser espaciosa para preparar cenas deliciosas en compañía de amigos.",
            contentEnglish = "My ideal house is bright, comfortable, and cozy. I would like large windows that let in sunlight in the morning and a small garden with mint plants. The kitchen should be spacious for preparing delicious dinners with friends."
        ),
        // Essay 9 (A2) - Shopping at Local Market
        EssayItem(
            id = 9,
            level = "A2",
            titleSpanish = "De compras en el Mercado Local",
            titleEnglish = "Shopping at the Local Market",
            contentSpanish = "Los sábados por la mañana me gusta ir al mercado local de verduras. Allí compro frutas frescas, pan artesanal y queso fresco directo de los agricultores. El ambiente es muy alegre y siempre converso amablemente con los vendedores.",
            contentEnglish = "On Saturday mornings I like going to the local vegetable market. There I buy fresh fruits, artisan bread, and fresh cheese directly from farmers. The atmosphere is very cheerful and I always talk kindly with the vendors."
        ),
        // Essay 10 (A2) - Favorite Season of the Year
        EssayItem(
            id = 10,
            level = "A2",
            titleSpanish = "Mi Estación del Año Preferida",
            titleEnglish = "My Favorite Season of the Year",
            contentSpanish = "La primavera es mi estación del año favorita. El clima es suave, los árboles se llenan de hojas verdes y las flores florecen por todas partes. Me encanta salir a montar en bicicleta por las tardes frescas y disfrutar de la naturaleza resplandeciente.",
            contentEnglish = "Spring is my favorite season of the year. The weather is mild, trees fill with green leaves, and flowers bloom everywhere. I love going for bike rides on cool afternoons and enjoying glowing nature."
        ),

        // ==================== B1 LEVEL (10 ESSAYS) ====================

        // Essay 11 (B1) - Future Ambitions & Career
        EssayItem(
            id = 11,
            level = "B1",
            titleSpanish = "Mis Metas y Ambiciones Futuras",
            titleEnglish = "My Future Goals and Ambitions",
            contentSpanish = "Mis metas futuras incluyen graduarme con honores de la universidad y desarrollar una carrera exitosa en el sector tecnológico. Me apasiona trabajar en proyectos internacionales que mejoren la calidad de vida de las personas y aprender varios idiomas fluidamente.",
            contentEnglish = "My future goals include graduating with honors from university and developing a successful career in the tech sector. I am passionate about working on international projects that improve people's quality of life and learning several languages fluently."
        ),
        // Essay 12 (B1) - Importance of Social Media
        EssayItem(
            id = 12,
            level = "B1",
            titleSpanish = "La Importancia de las Redes Sociales",
            titleEnglish = "The Importance of Social Media",
            contentSpanish = "Las redes sociales han transformado radicalmente nuestra forma de comunicarnos. Nos permiten mantener contacto constante con amigos distantes y compartir información valiosa. No obstante, es imprescindible utilizarlas con responsabilidad para preservar la privacidad y las conexiones reales.",
            contentEnglish = "Social media has radically transformed the way we communicate. It allows us to keep in constant contact with distant friends and share valuable information. However, it is essential to use it responsibly to preserve privacy and real-life connections."
        ),
        // Essay 13 (B1) - Benefits of Learning a Second Language
        EssayItem(
            id = 13,
            level = "B1",
            titleSpanish = "Beneficios de Aprender un Segundo Idioma",
            titleEnglish = "Benefits of Learning a Second Language",
            contentSpanish = "Aprender un segundo idioma abre infinitas oportunidades profesionales y personales. Mejora la flexibilidad cognitiva de nuestro cerebro, facilita el entendimiento de diversas culturas y nos permite viajar con mayor seguridad al comunicarnos directamente con los habitantes locales.",
            contentEnglish = "Learning a second language opens infinite professional and personal opportunities. It improves our brain's cognitive flexibility, facilitates understanding of diverse cultures, and allows us to travel more confidently by communicating directly with locals."
        ),
        // Essay 14 (B1) - Tips for a Healthy Lifestyle
        EssayItem(
            id = 14,
            level = "B1",
            titleSpanish = "Consejos para un Estilo de Vida Saludable",
            titleEnglish = "Tips for a Healthy Lifestyle",
            contentSpanish = "Mantener un estilo de vida saludable exige constancia en la alimentación y el ejercicio. Consumir frutas y verduras frescas, beber suficiente agua, dormir ocho horas nocturnas y gestionar el estrés diario son pilares fundamentales para garantizar nuestro bienestar integral.",
            contentEnglish = "Maintaining a healthy lifestyle requires consistency in diet and exercise. Eating fresh fruits and vegetables, drinking enough water, sleeping eight hours a night, and managing daily stress are fundamental pillars to guarantee overall well-being."
        ),
        // Essay 15 (B1) - Impact of Smartphones
        EssayItem(
            id = 15,
            level = "B1",
            titleSpanish = "El Impacto de los Teléfonos Inteligentes",
            titleEnglish = "The Impact of Smartphones",
            contentSpanish = "El teléfono inteligente es un dispositivo extraordinario que concentra herramientas educativas y de trabajo en la palma de la mano. Sin embargo, su uso excesivo puede generar distracción constante. Establecer momentos de desconexión diaria resulta esencial para la salud mental.",
            contentEnglish = "The smartphone is an extraordinary device that concentrates educational and work tools in the palm of your hand. However, excessive use can cause constant distraction. Establishing daily disconnect moments is essential for mental health."
        ),
        // Essay 16 (B1) - Environmental Protection
        EssayItem(
            id = 16,
            level = "B1",
            titleSpanish = "Acciones Cotidianas para Cuidar el Medio Ambiente",
            titleEnglish = "Everyday Actions to Care for the Environment",
            contentSpanish = "Cuidar nuestro planeta requiere el compromiso activo de cada ciudadano. Separar los residuos para reciclar, reducir el consumo de plásticos de un solo uso, ahorrar energía eléctrica y preferir el transporte público son acciones efectivas para frenar la contaminación ambiental.",
            contentEnglish = "Caring for our planet requires active commitment from every citizen. Separating waste for recycling, reducing single-use plastic consumption, saving electricity, and preferring public transit are effective actions to curb environmental pollution."
        ),
        // Essay 17 (B1) - Online vs In-Store Shopping
        EssayItem(
            id = 17,
            level = "B1",
            titleSpanish = "Compras en Línea vs Tiendas Físicas",
            titleEnglish = "Online vs In-Store Shopping",
            contentSpanish = "Las compras por internet brindan comodidad y acceso a catálogos globales desde cualquier lugar. Por otro lado, comprar en tiendas físicas permite verificar la calidad de los productos al instante y apoyar al comercio local. Ambas opciones se complementan perfectamente.",
            contentEnglish = "Online shopping provides convenience and access to global catalogs from anywhere. On the other hand, shopping in physical stores allows verifying product quality instantly and supporting local business. Both options complement each other perfectly."
        ),
        // Essay 18 (B1) - The Value of Friendship
        EssayItem(
            id = 18,
            level = "B1",
            titleSpanish = "El Verdadero Valor de la Amistad",
            titleEnglish = "The True Value of Friendship",
            contentSpanish = "La amistad auténtica se construye sobre bases sólidas de sinceridad, respeto y empatía. Un amigo verdadero nos acompaña en los momentos de alegría y nos brinda apoyo incondicional durante las dificultades. Cultivar estos lazos a lo largo del tiempo enriquece nuestra vida.",
            contentEnglish = "Authentic friendship is built on solid foundations of sincerity, respect, and empathy. A true friend accompanies us in moments of joy and provides unconditional support during difficulties. Cultivating these bonds over time enriches our lives."
        ),
        // Essay 19 (B1) - Influence of Music
        EssayItem(
            id = 19,
            level = "B1",
            titleSpanish = "La Influencia de la Música en Nuestra Vida",
            titleEnglish = "The Influence of Music in Our Life",
            contentSpanish = "La música tiene la capacidad única de transmitir emociones complejas y unir a personas de distintos orígenes. Escuchar melodías relajantes ayuda a concentrarse durante el estudio, mientras que los ritmos enérgicos motivan durante la práctica deportiva diaria.",
            contentEnglish = "Music has the unique ability to convey complex emotions and unite people of different backgrounds. Listening to relaxing melodies helps concentration during study, while energetic rhythms motivate during daily sports practice."
        ),
        // Essay 20 (B1) - Remote Work Pros and Cons
        EssayItem(
            id = 20,
            level = "B1",
            titleSpanish = "Ventajas y Desafíos del Trabajo Remoto",
            titleEnglish = "Advantages and Challenges of Remote Work",
            contentSpanish = "El trabajo desde casa ofrece mayor autonomía y ahorra tiempo en desplazamientos. No obstante, exige una sólida autodisciplina para organizar los horarios laborales sin interferir con la vida personal. La clave reside en mantener límites bien definidos entre el trabajo y el descanso.",
            contentEnglish = "Working from home offers greater autonomy and saves commute time. However, it requires strong self-discipline to organize work schedules without interfering with personal life. The key lies in maintaining well-defined boundaries between work and rest."
        )
    )
}
