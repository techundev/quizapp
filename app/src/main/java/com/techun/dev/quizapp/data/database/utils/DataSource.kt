package com.techun.dev.quizapp.data.database.utils

import com.techun.dev.quizapp.domain.models.Question

object DataSource {
    val mockQuestions = listOf(
        Question(
            text = "¿Cómo se llama el elfo doméstico de la familia Malfoy?",
            imageUrl = "https://fotografias.antena3.com/clipping/cmsimages01/2017/06/20/AE3F2445-1742-4973-8B27-CE067DE63E53/69.jpg?crop=885,498,x0,y0&width=1280&height=720&optimize=high&format=webply",
            options = listOf("Kreacher", "Dobby", "Winky", "Hokey"),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Cuál es el hechizo utilizado para desarmar a un oponente?",
            imageUrl = "https://es.web.img3.acsta.net/newsv7/21/03/09/16/18/2129719.jpg",
            options = listOf("Stupefy", "Crucio", "Expelliarmus", "Expecto Patronum"),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿En qué casa de Hogwarts fue asignado Harry Potter?",
            imageUrl = "https://multiplicityweb.com/wp-content/uploads/2016/07/harry.jpeg",
            options = listOf("Slytherin", "Hufflepuff", "Ravenclaw", "Gryffindor"),
            correctAnswerIndex = 3
        ),
        Question(
            text = "¿Quién es el 'Príncipe Mestizo'?",
            imageUrl = "https://static.wikia.nocookie.net/harrypotter/images/b/b1/Property_of_the_Half-Blood_Prince.jpg/revision/latest?cb=20120729064810",
            options = listOf("Severus Snape", "Harry Potter", "Tom Riddle", "Albus Dumbledore"),
            correctAnswerIndex = 0
        ),
        Question(
            text = "¿Qué forma tiene el Patronus de Hermione Granger?",
            imageUrl = "https://es.web.img2.acsta.net/newsv7/16/09/24/14/05/3572270.jpg",
            options = listOf("Ciervo", "Nutria", "Cisne", "Gato"),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Cuál es el nombre del perro de tres cabezas que custodia la Piedra Filosofal?",
            imageUrl = "https://cdn0.ecologiaverde.com/es/posts/5/7/8/fluffy_4875_5_600.jpg",
            options = listOf("Fang", "Aragog", "Fluffy", "Norbert"),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Qué posición juega Harry en el equipo de Quidditch?",
            imageUrl = "https://static.wikia.nocookie.net/esharrypotter/images/f/f1/003-0.jpg/revision/latest?cb=20150503165055",
            options = listOf("Buscador", "Cazador", "Guardián", "Golpeador"),
            correctAnswerIndex = 0
        ),
        Question(
            text = "¿Quién mató a Sirius Black?",
            imageUrl = "https://contentful.harrypotter.com/usf1vwtuqyxm/4tp5yVAJXi0USMyGAOgOE4/6f710b9dee411d48c5838f97c142847c/SiriusBlack_WB_F5_HarryAndSiriusStandingDepartmentOfMysteries_Still_080615_Land.jpg?q=75&fm=jpg&w=2560",
            options = listOf(
                "Lord Voldemort", "Severus Snape", "Bellatrix Lestrange", "Lucius Malfoy"
            ),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Cómo se llama el mapa que muestra a todos en Hogwarts?",
            imageUrl = "https://wallpapers.com/images/featured/el-mapa-del-merodeador-s9629yg5b7xup5ue.jpg",
            options = listOf(
                "Mapa del Tesoro",
                "Mapa del Merodeador",
                "Mapa de Albus",
                "Mapa de los Secretos"
            ),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Qué objeto utiliza Hermione para asistir a varias clases a la vez?",
            imageUrl = "https://sm.ign.com/ign_latam/screenshot/default/hermione_y9du.jpg",
            options = listOf(
                "Giratiempo", "Varita de Saúco", "Capa de Invisibilidad", "Pensadero"
            ),
            correctAnswerIndex = 0
        ),
        Question(
            text = "¿Cuál es el núcleo de la varita de Harry?",
            imageUrl = "https://sm.ign.com/ign_latam/screenshot/default/harrywand_33y6.jpg",
            options = listOf(
                "Pelo de unicornio",
                "Fibra de corazón de dragón",
                "Pluma de fénix",
                "Pelo de veela"
            ),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Quién es el padrino de Harry Potter?",
            imageUrl = "https://fotografias.antena3.com/clipping/cmsimages02/2019/09/12/15BE445C-5292-4B78-9260-DC9A647A4716/69.jpg?crop=1200,675,x0,y0&width=1280&height=720&optimize=high&format=webply",
            options = listOf("Remus Lupin", "Sirius Black", "Rubeus Hagrid", "Arthur Weasley"),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Qué criatura vive en la Cámara de los Secretos?",
            imageUrl = "https://i.blogs.es/506de6/harry-potter-basilisco/500_333.webp",
            options = listOf("Basilisco", "Acromántula", "Dragón", "Esfinge"),
            correctAnswerIndex = 0
        ),
        Question(
            text = "¿Cómo se llama la calle donde viven los Dursley?",
            imageUrl = "https://estaticos-cdn.prensaiberica.es/clip/186f3948-2d72-4d68-889e-b8290bbc4a80_16-9-aspect-ratio_default_0.jpg",
            options = listOf(
                "Privet Drive", "Grimmauld Place", "Spinners End", "Little Hangleton"
            ),
            correctAnswerIndex = 0
        ),
        Question(
            text = "¿Cuál es el verdadero nombre de Lord Voldemort?",
            imageUrl = "https://img.playbuzz.com/image/upload/ar_1.5,c_pad,f_jpg,b_auto/q_auto:good,f_auto,fl_lossy,w_480,c_limit,dpr_1/cdn/20ebee48-4eb9-488c-ae30-c8858feef4ec/3c9b067d-8499-4c99-80e0-5aadfd38e6e7_560_420.jpg",
            options = listOf(
                "Lucius Malfoy", "Gellert Grindelwald", "Tom Riddle", "Salazar Slytherin"
            ),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Qué profesor enseña Transformaciones?",
            imageUrl = "https://www.lavanguardia.com/files/image_449_220/uploads/2024/09/27/66f6d4cc2c90c.png",
            options = listOf("Snape", "Flitwick", "Sprout", "McGonagall"),
            correctAnswerIndex = 3
        ),
        Question(
            text = "¿Cómo se llama el sauce que golpea?",
            imageUrl = "https://i.pinimg.com/474x/5b/87/3d/5b873d26f5dc39819347ed7de1ab5eb4.jpg",
            options = listOf("Sauce Llorón", "Sauce Boxeador", "Sauce Viejo", "Sauce Mágico"),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Qué animal es la mascota de Neville?",
            imageUrl = "https://peru21.pe/sites/default/efsfiles/2023-10/X7PB6Q5DABBFRAAYJAQUU5A7H4_0.jpg",
            options = listOf("Sapo", "Rata", "Lechuza", "Gato"),
            correctAnswerIndex = 0
        ),
        Question(
            text = "¿Quién fue el primer director de Hogwarts conocido?",
            imageUrl = "https://m.media-amazon.com/images/S/pv-target-images/83baa6f086a496d5cc5fb9ad2461a163158d0ff7ce2bc0a6aa491d37cc61efde._SX1080_FMjpg_.jpg",
            options = listOf(
                "Phineas Nigellus", "Armando Dippet", "Albus Dumbledore", "Rowena Ravenclaw"
            ),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Cómo se llama la estación de tren mágica?",
            imageUrl = "https://revistaplaneo.cl/wp-content/uploads/2023/05/Im_4-3.jpg",
            options = listOf("King's Cross", "Paddington", "Waterloo", "Victoria"),
            correctAnswerIndex = 0
        ),
        Question(
            text = "¿Qué es un Horrocrux?",
            imageUrl = "https://blog.erikstore.com/wp-content/uploads/2024/11/HORROCRUXES.jpg",
            options = listOf("Una varita", "Un fragmento de alma", "Una poción", "Un hechizo"),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Quién es 'Ojoloco'?",
            imageUrl = "https://i.pinimg.com/736x/7e/d7/73/7ed773fdc4db448afcc34835f8d70498.jpg",
            options = listOf(
                "Albus Dumbledore", "Remus Lupin", "Alastor Moody", "Kingsley Shacklebolt"
            ),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Qué dulce hace que saltes como rana?",
            imageUrl = "https://okdiario.com/img/2021/11/10/grageas-o-la-rana-de-chocolate-que-debes-probar-como-hizo-harry-potter.jpg",
            options = listOf(
                "Grageas", "Ranas de Chocolate", "Varitas de Regaliz", "Moscas de Café"
            ),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Cómo se llama el bus para magos?",
            imageUrl = "https://minicarfilms.com/wp-content/uploads/2024/09/minicarfilms-harry-potter-autobus-noctambulo-02.jpg",
            options = listOf("Bus Noctámbulo", "Magic Bus", "Expreso de Hogwarts", "Vuelo 714"),
            correctAnswerIndex = 0
        ),
        Question(
            text = "¿Quién es el autor de 'Animales Fantásticos'?",
            imageUrl = "https://www.aceprensa.com/wp-content/uploads/2016/11/259316-0-683x1024.jpg",
            options = listOf(
                "Gilderoy Lockhart", "Newt Scamander", "Bathilda Bagshot", "Rita Skeeter"
            ),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Quién fue el primer director de Hogwarts conocido?",
            imageUrl = "https://m.media-amazon.com/images/S/pv-target-images/83baa6f086a496d5cc5fb9ad2461a163158d0ff7ce2bc0a6aa491d37cc61efde._SX1080_FMjpg_.jpg",
            options = listOf(
                "Phineas Nigellus", "Armando Dippet", "Albus Dumbledore", "Rowena Ravenclaw"
            ),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Cómo se llama la estación de tren mágica?",
            imageUrl = "https://revistaplaneo.cl/wp-content/uploads/2023/05/Im_4-3.jpg",
            options = listOf("King's Cross", "Paddington", "Waterloo", "Victoria"),
            correctAnswerIndex = 0
        ),
        Question(
            text = "¿Qué es un Horrocrux?",
            imageUrl = "https://blog.erikstore.com/wp-content/uploads/2024/11/HORROCRUXES.jpg",
            options = listOf("Una varita", "Un fragmento de alma", "Una poción", "Un hechizo"),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Quién es 'Ojoloco'?",
            imageUrl = "https://i.pinimg.com/736x/7e/d7/73/7ed773fdc4db448afcc34835f8d70498.jpg",
            options = listOf(
                "Albus Dumbledore", "Remus Lupin", "Alastor Moody", "Kingsley Shacklebolt"
            ),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Qué dulce hace que saltes como rana?",
            imageUrl = "https://okdiario.com/img/2021/11/10/grageas-o-la-rana-de-chocolate-que-debes-probar-como-hizo-harry-potter.jpg",
            options = listOf(
                "Grageas", "Ranas de Chocolate", "Varitas de Regaliz", "Moscas de Café"
            ),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Cómo se llama el bus para magos?",
            imageUrl = "https://minicarfilms.com/wp-content/uploads/2024/09/minicarfilms-harry-potter-autobus-noctambulo-02.jpg",
            options = listOf("Bus Noctámbulo", "Magic Bus", "Expreso de Hogwarts", "Vuelo 714"),
            correctAnswerIndex = 0
        ),
        Question(
            text = "¿Quién es el autor de 'Animales Fantásticos'?",
            imageUrl = "https://www.aceprensa.com/wp-content/uploads/2016/11/259316-0-683x1024.jpg",
            options = listOf(
                "Gilderoy Lockhart", "Newt Scamander", "Bathilda Bagshot", "Rita Skeeter"
            ),
            correctAnswerIndex = 1
        ),
    )
}