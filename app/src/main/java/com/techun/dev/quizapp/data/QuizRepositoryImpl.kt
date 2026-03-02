package com.techun.dev.quizapp.data

import com.techun.dev.quizapp.domain.models.Question
import com.techun.dev.quizapp.domain.models.UserScore
import com.techun.dev.quizapp.domain.repository.QuizRepository

class QuizRepositoryImpl : QuizRepository {
    override suspend fun getRandomQuestions(): List<Question> {
        val mockQuestions = listOf(
            Question(
                text = "¿Cómo se llama el elfo doméstico de la familia Malfoy?",
                imageUrl = "https://example.com/dobby.jpg",
                options = listOf("Kreacher", "Dobby", "Winky", "Hokey"),
                correctAnswerIndex = 1
            ),
            Question(
                text = "¿Cuál es el hechizo utilizado para desarmar a un oponente?",
                imageUrl = "https://example.com/expelliarmus.jpg",
                options = listOf("Stupefy", "Crucio", "Expelliarmus", "Expecto Patronum"),
                correctAnswerIndex = 2
            ),
            Question(
                text = "¿En qué casa de Hogwarts fue asignado Harry Potter?",
                imageUrl = "https://example.com/sorting_hat.jpg",
                options = listOf("Slytherin", "Hufflepuff", "Ravenclaw", "Gryffindor"),
                correctAnswerIndex = 3
            ),
            Question(
                text = "¿Quién es el 'Príncipe Mestizo'?",
                imageUrl = "https://example.com/half_blood_prince.jpg",
                options = listOf("Severus Snape", "Harry Potter", "Tom Riddle", "Albus Dumbledore"),
                correctAnswerIndex = 0
            ),
            Question(
                text = "¿Qué forma tiene el Patronus de Hermione Granger?",
                imageUrl = "https://example.com/patronus.jpg",
                options = listOf("Ciervo", "Nutria", "Cisne", "Gato"),
                correctAnswerIndex = 1
            ),
            Question(
                text = "¿Cuál es el nombre del perro de tres cabezas que custodia la Piedra Filosofal?",
                imageUrl = "https://example.com/fluffy.jpg",
                options = listOf("Fang", "Aragog", "Fluffy", "Norbert"),
                correctAnswerIndex = 2
            ),
            Question(
                text = "¿Qué posición juega Harry en el equipo de Quidditch?",
                imageUrl = "https://example.com/quidditch.jpg",
                options = listOf("Buscador", "Cazador", "Guardián", "Golpeador"),
                correctAnswerIndex = 0
            ),
            Question(
                text = "¿Quién mató a Sirius Black?",
                imageUrl = "https://example.com/bellatrix.jpg",
                options = listOf("Lord Voldemort", "Severus Snape", "Bellatrix Lestrange", "Lucius Malfoy"),
                correctAnswerIndex = 2
            ),
            Question(
                text = "¿Cómo se llama el mapa que muestra a todos en Hogwarts?",
                imageUrl = "https://example.com/map.jpg",
                options = listOf("Mapa del Tesoro", "Mapa del Merodeador", "Mapa de Albus", "Mapa de los Secretos"),
                correctAnswerIndex = 1
            ),
            Question(
                text = "¿Qué objeto utiliza Hermione para asistir a varias clases a la vez?",
                imageUrl = "https://example.com/time_turner.jpg",
                options = listOf("Giratiempo", "Varita de Saúco", "Capa de Invisibilidad", "Pensadero"),
                correctAnswerIndex = 0
            ),
            Question(text = "¿Cuál es el núcleo de la varita de Harry?", imageUrl = "https://url.com", options = listOf("Pelo de unicornio", "Fibra de corazón de dragón", "Pluma de fénix", "Pelo de veela"), correctAnswerIndex = 2),
            Question(text = "¿Quién es el padrino de Harry Potter?", imageUrl = "https://url.com", options = listOf("Remus Lupin", "Sirius Black", "Rubeus Hagrid", "Arthur Weasley"), correctAnswerIndex = 1),
            Question(text = "¿Qué criatura vive en la Cámara de los Secretos?", imageUrl = "https://url.com", options = listOf("Basilisco", "Acromántula", "Dragón", "Esfinge"), correctAnswerIndex = 0),
            Question(text = "¿Cómo se llama la calle donde viven los Dursley?", imageUrl = "https://url.com", options = listOf("Privet Drive", "Grimmauld Place", "Spinners End", "Little Hangleton"), correctAnswerIndex = 0),
            Question(text = "¿Cuál es el verdadero nombre de Lord Voldemort?", imageUrl = "https://url.com", options = listOf("Lucius Malfoy", "Gellert Grindelwald", "Tom Riddle", "Salazar Slytherin"), correctAnswerIndex = 2),
            Question(text = "¿Qué profesor enseña Transformaciones?", imageUrl = "https://url.com", options = listOf("Snape", "Flitwick", "Sprout", "McGonagall"), correctAnswerIndex = 3),
            Question(text = "¿Qué fruta hay que hacerle cosquillas para entrar a las cocinas?", imageUrl = "https://url.com", options = listOf("Manzana", "Pera", "Plátano", "Uva"), correctAnswerIndex = 1),
            Question(text = "¿Cómo se llama el sauce que golpea?", imageUrl = "https://url.com", options = listOf("Sauce Llorón", "Sauce Boxeador", "Sauce Viejo", "Sauce Mágico"), correctAnswerIndex = 1),
            Question(text = "¿Qué animal es la mascota de Neville?", imageUrl = "https://url.com", options = listOf("Sapo", "Rata", "Lechuza", "Gato"), correctAnswerIndex = 0),
            Question(text = "¿Quién fue el primer director de Hogwarts conocido?", imageUrl = "https://url.com", options = listOf("Phineas Nigellus", "Armando Dippet", "Albus Dumbledore", "Rowena Ravenclaw"), correctAnswerIndex = 1),
            Question(text = "¿Cómo se llama la estación de tren mágica?", imageUrl = "https://url.com", options = listOf("King's Cross", "Paddington", "Waterloo", "Victoria"), correctAnswerIndex = 0),
            Question(text = "¿Cuál es el número de la plataforma?", imageUrl = "https://url.com", options = listOf("9", "10", "9 3/4", "7 1/2"), correctAnswerIndex = 2),
            Question(text = "¿Qué es un Horrocrux?", imageUrl = "https://url.com", options = listOf("Una varita", "Un fragmento de alma", "Una poción", "Un hechizo"), correctAnswerIndex = 1),
            Question(text = "¿Quién es 'Ojoloco'?", imageUrl = "https://url.com", options = listOf("Albus Dumbledore", "Remus Lupin", "Alastor Moody", "Kingsley Shacklebolt"), correctAnswerIndex = 2),
            Question(text = "¿Qué dulce hace que saltes como rana?", imageUrl = "https://url.com", options = listOf("Grageas", "Ranas de Chocolate", "Varitas de Regaliz", "Moscas de Café"), correctAnswerIndex = 1),
            Question(text = "¿Cómo se llama el bus para magos?", imageUrl = "https://url.com", options = listOf("Bus Noctámbulo", "Magic Bus", "Expreso de Hogwarts", "Vuelo 714"), correctAnswerIndex = 0),
            Question(text = "¿Quién es el autor de 'Animales Fantásticos'?", imageUrl = "https://url.com", options = listOf("Gilderoy Lockhart", "Newt Scamander", "Bathilda Bagshot", "Rita Skeeter"), correctAnswerIndex = 1),
            Question(text = "¿Qué hechizo abre puertas?", imageUrl = "https://url.com", options = listOf("Alohomora", "Lumos", "Nox", "Accio"), correctAnswerIndex = 0),
            Question(text = "¿Qué poción permite cambiar de apariencia?", imageUrl = "https://url.com", options = listOf("Felix Felicis", "Multijugos", "Amortentia", "Veritaserum"), correctAnswerIndex = 1),
            Question(text = "¿Qué es un Squib?", imageUrl = "https://url.com", options = listOf("Un mago oscuro", "Alguien sin magia de padres magos", "Un fantasma", "Un elfo libre"), correctAnswerIndex = 1),
            Question(text = "¿Cómo se llama la búho de Harry?", imageUrl = "https://url.com", options = listOf("Hermes", "Pigwidgeon", "Hedwig", "Errol"), correctAnswerIndex = 2),
            Question(text = "¿Qué madera es la varita de Saúco?", imageUrl = "https://url.com", options = listOf("Acebo", "Saúco", "Vid", "Roble"), correctAnswerIndex = 1),
            Question(text = "¿Qué dragón enfrenta Harry en el Torneo?", imageUrl = "https://url.com", options = listOf("Colacuerno Húngaro", "Hébrido Negro", "Galés Verde", "Bola de Fuego"), correctAnswerIndex = 0),
            Question(text = "¿Quién es la madre de Harry?", imageUrl = "https://url.com", options = listOf("Petunia", "Molly", "Lily", "Narcissa"), correctAnswerIndex = 2),
            Question(text = "¿En qué se convierte un Boggart frente a Ron?", imageUrl = "https://url.com", options = listOf("Payaso", "Araña", "Serpiente", "Snape"), correctAnswerIndex = 1),
            Question(text = "¿Qué significa 'Lumos'?", imageUrl = "https://url.com", options = listOf("Oscuridad", "Luz", "Vuelo", "Fuego"), correctAnswerIndex = 1),
            Question(text = "¿Cómo se llama el pueblo cerca de Hogwarts?", imageUrl = "https://url.com", options = listOf("Hogsmeade", "Godric's Hollow", "Ottery St Catchpole", "Little Norton"), correctAnswerIndex = 0),
            Question(text = "¿Qué animal es la animaga de Rita Skeeter?", imageUrl = "https://url.com", options = listOf("Gato", "Escarabajo", "Rata", "Perro"), correctAnswerIndex = 1),
            Question(text = "¿Quién es el dueño original de la Capa de Invisibilidad?", imageUrl = "https://url.com", options = listOf("Dumbledore", "Voldemort", "James Potter", "Ignotus Peverell"), correctAnswerIndex = 3),
            Question(text = "¿Qué criatura tira de los carruajes?", imageUrl = "https://url.com", options = listOf("Hipogrifos", "Thestrals", "Unicornios", "Centauros"), correctAnswerIndex = 1),
            Question(text = "¿Cómo se llama el hermano de Albus Dumbledore?", imageUrl = "https://url.com", options = listOf("Aberforth", "Ariana", "Percival", "Gellert"), correctAnswerIndex = 0),
            Question(text = "¿Cuál es la debilidad del Lazo del Diablo?", imageUrl = "https://url.com", options = listOf("Agua", "Oscuridad", "Luz solar", "Viento"), correctAnswerIndex = 2),
            Question(text = "¿Quién destruyó el último Horrocrux (Nagini)?", imageUrl = "https://url.com", options = listOf("Harry", "Ron", "Hermione", "Neville"), correctAnswerIndex = 3),
            Question(text = "¿Cómo se llama el gato de Filch?", imageUrl = "https://url.com", options = listOf("Sra. Norris", "Crookshanks", "Patas", "Pelusa"), correctAnswerIndex = 0),
            Question(text = "¿Qué hechizo repele a un Dementor?", imageUrl = "https://url.com", options = listOf("Expecto Patronum", "Riddikulus", "Crucio", "Imperio"), correctAnswerIndex = 0),
            Question(text = "¿Quién es el profesor de Herbología?", imageUrl = "https://url.com", options = listOf("Snape", "Sprout", "Flitwick", "Binns"), correctAnswerIndex = 1),
            Question(text = "¿Cuál es la sede de la Orden del Fénix?", imageUrl = "https://url.com", options = listOf("Grimmauld Place 12", "La Madriguera", "Mansión Malfoy", "Concha de Mar"), correctAnswerIndex = 0),
            Question(text = "¿Cómo se llama el hijo de Harry?", imageUrl = "https://url.com", options = listOf("James Sirius", "Albus Severus", "Lily Luna", "Todas las anteriores"), correctAnswerIndex = 3),
            Question(text = "¿Qué organización fundó Hermione?", imageUrl = "https://url.com", options = listOf("E.D.", "P.E.D.D.O.", "Orden del Fénix", "Mortífagos"), correctAnswerIndex = 1),
            Question(text = "¿Quién ganó la Copa de las Casas en el primer año?", imageUrl = "https://url.com", options = listOf("Slytherin", "Gryffindor", "Ravenclaw", "Hufflepuff"), correctAnswerIndex = 1)
        )

        return mockQuestions.shuffled().take(5)
    }

    override suspend fun saveScore(userScore: UserScore) {
        TODO("Not yet implemented")
    }
}