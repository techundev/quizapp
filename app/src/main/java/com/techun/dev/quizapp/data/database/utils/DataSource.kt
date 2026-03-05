package com.techun.dev.quizapp.data.database.utils

import com.techun.dev.quizapp.domain.models.Question

object DataSource {
    val mockQuestions = listOf(
        Question(
            text = "¿Cómo se llama el castillo donde estudian los magos?",
            imageUrl = "https://static.wikia.nocookie.net/esharrypotter/images/2/23/Hogwartsmatte1c2_%282%29.jpg/revision/latest?cb=20110516235323",
            options = listOf("Azkaban", "Hogwarts", "Durmstrang", "Beauxbatons"),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Cómo se llama la pequeña bola dorada alada del Quidditch?",
            imageUrl = "https://contentful.harrypotter.com/usf1vwtuqyxm/18WJGtEudbLiRtMsjz8VeU/bc3d6f90091c7303a434ce6f38a05061/K-Swiss_x_Harry_Potter_Firebolt_Teaser_Images_K-Swiss_x_Harry_Potter_Firebolt_2.jpg",
            options = listOf("Quaffle", "Bludger", "Golden Snitch", "Nimbus"),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Qué objeto decide a qué casa de Hogwarts pertenece cada estudiante?",
            imageUrl = "https://st1.uvnimg.com/d1/9e/6186a6484db9967d8e9061ff4c29/hermione-en-el-sombrero-seleccionador-harry-potter.jpg",
            options = listOf(
                "La Varita del Destino",
                "El Espejo de Erised",
                "El Sombrero Seleccionador",
                "El Mapa del Merodeador"
            ),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Cuál es el nombre del villano principal de la saga?",
            imageUrl = "https://hips.hearstapps.com/es.h-cdn.co/fotoes/images/cinefilia/que-villano-de-harry-potter-eres/117320613-1-esl-ES/Que-villano-de-Harry-Potter-eres.jpg",
            options = listOf(
                "Bellatrix Lestrange",
                "Lucius Malfoy",
                "Lord Voldemort",
                "Grindelwald"
            ),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Cómo se llama el elfo doméstico que ayuda a Harry?",
            imageUrl = "https://contentful.harrypotter.com/usf1vwtuqyxm/68gfGWd2SDOBdgAtDA4DR9/f476cd3f2569f733ee933d2b022d7c91/WB-HP-F7-deathly-hallows-dobby-web-landscape.jpg?w=1200&fit=fill&f=top",
            options = listOf("Kreacher", "Winky", "Dobby", "Hokey"),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Cómo se llama el callejón mágico donde los magos compran sus suministros?",
            imageUrl = "https://media.desenio.com/site_images/68631af8603ad773cc39b735_1960951366_WB0007-5.jpg",
            options = listOf("Knockturn Alley", "Diagon Alley", "Grimmauld Place", "Hogsmeade"),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Qué criatura oscura se alimenta de la felicidad de las personas?",
            imageUrl = "https://monsterlegacy.net/wp-content/uploads/2017/03/dementorconc.jpg",
            options = listOf("Boggart", "Dementor", "Inferi", "Nundu"),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Desde qué andén sale el Expreso de Hogwarts?",
            imageUrl = "https://static.wikia.nocookie.net/esharrypotter/images/c/c8/Cross11.jpg/revision/latest?cb=20101217041623",
            options = listOf("Andén 7½", "Andén 10¾", "Andén 9¾", "Andén 8½"),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Qué hechizo invoca el Patronus de Harry, que tiene forma de ciervo?",
            imageUrl = "https://blog.erikstore.com/wp-content/uploads/2024/05/HECHIZOS_HARRY_POTTER-min.jpg",
            options = listOf("Riddikulus", "Lumos", "Expecto Patronum", "Expelliarmus"),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Dónde vive el guardabosques Hagrid en los terrenos de Hogwarts?",
            imageUrl = "https://kurogami.com/img/productos/40/d4/puzzle-1500-piezas-mapa-de-hogwarts-harry-potter.jpg",
            options = listOf(
                "En el Bosque Prohibido",
                "En la Torre de Gryffindor",
                "En una cabaña junto al lago",
                "En los sótanos de Hogwarts"
            ),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Qué fantasma llora en los baños de Hogwarts?",
            imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS7ZTxueCplx6Tip0W6QjvQSYwZghKAScgTLg&s",
            options = listOf(
                "Nick Casi Decapitado",
                "El Barón Sangriento",
                "La Dama Gris",
                "Myrtle la Llorona"
            ),
            correctAnswerIndex = 3
        ),
        Question(
            text = "¿Cómo se llama el torneo de magia entre escuelas en 'El Cáliz de Fuego'?",
            imageUrl = "https://www.puertadetannhauser.es/images_tiny/torneo_de_los_tres_magos.jpg",
            options = listOf(
                "La Copa de los Tres Magos",
                "El Torneo de los Campeones",
                "El Torneo de los Tres Magos",
                "El Gran Torneo Mágico"
            ),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Quién es el padrino encarcelado en Azkaban que resulta ser inocente?",
            imageUrl = "https://static.wikia.nocookie.net/esharrypotter/images/6/63/V5_Orden_del_F%C3%A9nix_original.jpg/revision/latest?cb=20211231142839",
            options = listOf(
                "Remus Lupin",
                "Peter Pettigrew",
                "Sirius Black",
                "Mundungus Fletcher"
            ),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Cuál de estos objetos NO es un Horcrux de Voldemort?",
            imageUrl = "https://www.jedishop.eu/_obchody/www.jedishop.cz/prilohy/334/harry-potter-replika-1-1-lord-voldemort-s-horcrux.jpg.big.jpg",
            options = listOf(
                "El locket de Slytherin",
                "La copa de Hufflepuff",
                "La capa invisible de Harry",
                "El diario de Tom Riddle"
            ),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Quién es el director de Hogwarts durante la mayor parte de la saga?",
            imageUrl = "https://cloudfront-us-east-1.images.arcpublishing.com/eluniverso/H4A6JRXQCREV5OH4GKRSGZGVCI.png",
            options = listOf(
                "Minerva McGonagall",
                "Albus Dumbledore",
                "Severus Snape",
                "Dolores Umbridge"
            ),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Qué mapa muestra cada rincón de Hogwarts y la ubicación de sus habitantes?",
            imageUrl = "https://lafrikileria.com/254777/harry-potter-poster-en-pergamino-mapa-del-merodeador.jpg",
            options = listOf(
                "El Mapa de los Merodeadores",
                "El Mapa del Cazador",
                "El Atlas de Hogwarts",
                "El Mapa del Destino"
            ),
            correctAnswerIndex = 0
        ),
        Question(
            text = "¿Qué criatura gigante habita en la Cámara de los Secretos?",
            imageUrl = "https://www.infobae.com/new-resizer/wDhtke-a947-3Obf3cTfvX8c7no=/arc-anglerfish-arc2-prod-infobae/public/GJ37JMN6JJFNBOB6OJYWNGCLHE.png",
            options = listOf("Manticora", "Basilisco", "Hidra", "Dragón Húngaro"),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Cómo se llama la excéntrica estudiante de Ravenclaw amiga de Harry?",
            imageUrl = "https://img.playbuzz.com/image/upload/ar_1.5,c_pad,f_jpg,b_auto/q_auto:good,f_auto,fl_lossy,w_480,c_limit,dpr_1/cdn/de03c89a-345e-4fc8-88ef-763990cb7769/17fc55f2-9819-4c4c-8afd-67c642a25872_560_420.jpg",
            options = listOf("Cho Chang", "Ginny Weasley", "Luna Lovegood", "Lavender Brown"),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Cómo se llama el tren que lleva a los estudiantes a Hogwarts?",
            imageUrl = "https://images.musement.com/cover/0156/66/adobestock-98679277-jpeg_header-15565585.jpg",
            options = listOf(
                "El Orient Express",
                "El Expreso de Hogwarts",
                "El Tren de los Magos",
                "El Rayo Escarlata"
            ),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Qué símbolo representa las tres reliquias más poderosas del mundo mágico?",
            imageUrl = "https://i.pinimg.com/originals/3c/e8/f7/3ce8f7988870fa557d65e00e7e8092b4.jpg",
            options = listOf(
                "El símbolo de Gryffindor",
                "El símbolo de los Expoliamuertos",
                "El símbolo de las Reliquias de la Muerte",
                "El símbolo de los Aurors"
            ),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Quién destruye finalmente la última Horcrux matando a Nagini?",
            imageUrl = "https://www.grunge.com/img/gallery/the-south-asian-legend-that-inspired-nagini-in-harry-potter/l-intro-1638466632.jpg",
            options = listOf(
                "Harry Potter",
                "Hermione Granger",
                "Ron Weasley",
                "Neville Longbottom"
            ),
            correctAnswerIndex = 3
        ),
        Question(
            text = "¿Qué poción permite a quien la toma transformarse en otra persona?",
            imageUrl = "https://static.wikia.nocookie.net/esharrypotter/images/2/2b/Pociones.png/revision/latest?cb=20100318000121",
            options = listOf(
                "Poción Veritaserum",
                "Poción Multijugos",
                "Poción Felix Felicis",
                "Poción Amorentia"
            ),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Cuál es la varita más poderosa de la historia del mundo mágico?",
            imageUrl = "https://blog.erikstore.com/wp-content/uploads/2025/01/BannerBlog_VARITAS_HARRYPOTTER.jpg",
            options = listOf(
                "La Varita de Harry Potter",
                "La Varita de Saúco",
                "La Varita de Fleur Delacour",
                "La Varita de Dumbledore original"
            ),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Qué enorme araña vive en el Bosque Prohibido?",
            imageUrl = "https://blog.erikstore.com/wp-content/uploads/2025/01/BannerBlog_CRIATURAS_HARRY_POTTER.jpg",
            options = listOf("Shelob", "Aragog", "Acromantula", "Arachne"),
            correctAnswerIndex = 1
        ),
        Question(
            text = "¿Cómo se llama el banco de los magos custodiado por duendes?",
            imageUrl = "https://blog.discoveruniversal.com/wp-content/uploads/2022/07/EscapefromGingotts_GoblinHeader.jpg",
            options = listOf(
                "Gringotts",
                "Vault & Quill",
                "Ollivanders Bank",
                "The Magical Treasury"
            ),
            correctAnswerIndex = 0
        ),
        Question(
            text = "¿Qué espejo muestra el deseo más profundo del corazón de quien lo mira?",
            imageUrl = "https://static.wikia.nocookie.net/esharrypotter/images/b/b0/Erised.png/revision/latest?cb=20140120170150",
            options = listOf(
                "El Espejo Encantado",
                "El Espejo de Oesed",
                "El Espejo del Tiempo",
                "El Espejo de Erised"
            ),
            correctAnswerIndex = 3
        ),
        Question(
            text = "¿Quién es la mejor amiga de Harry conocida por su brillantez académica?",
            imageUrl = "https://img.playbuzz.com/image/upload/ar_1.5,c_pad,f_jpg,b_auto/q_auto:good,f_auto,fl_lossy,w_480,c_limit,dpr_1/cdn/de03c89a-345e-4fc8-88ef-763990cb7769/17fc55f2-9819-4c4c-8afd-67c642a25872_560_420.jpg",
            options = listOf("Luna Lovegood", "Ginny Weasley", "Hermione Granger", "Cho Chang"),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Cuál es el apellido del antagonista estudiantil de Slytherin y rival de Harry?",
            imageUrl = "https://static0.cbrimages.com/wordpress/wp-content/uploads/2022/03/hp-rivals.jpg",
            options = listOf("Crabbe", "Goyle", "Nott", "Malfoy"),
            correctAnswerIndex = 3
        ),
        Question(
            text = "¿Cómo se llama el árbol mágico violento ubicado en los jardines de Hogwarts?",
            imageUrl = "https://i.pinimg.com/474x/5b/87/3d/5b873d26f5dc39819347ed7de1ab5eb4.jpg",
            options = listOf(
                "El Sauce Boxeador",
                "El Árbol del Mal",
                "El Sauce Whomping",
                "El Árbol Encantado"
            ),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Cómo se llama el perro de tres cabezas que custodia la Piedra Filosofal?",
            imageUrl = "https://cdn0.ecologiaverde.com/es/posts/5/7/8/fluffy_4875_5_600.jpg",
            options = listOf("Cerberus", "Rex", "Fluffy", "Fang"),
            correctAnswerIndex = 2
        ),
        Question(
            text = "¿Cuál es el hechizo utilizado para desarmar a un oponente?",
            imageUrl = "https://es.web.img3.acsta.net/newsv7/21/03/09/16/18/2129719.jpg",
            options = listOf("Stupefy", "Crucio", "Expelliarmus", "Expecto Patronum"),
            correctAnswerIndex = 2
        )
    )


    val questions = listOf(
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