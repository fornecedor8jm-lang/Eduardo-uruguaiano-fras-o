package com.example.data

data class MediaItem(
    val id: String,
    val title: String,
    val category: String, // e.g. "Temporada 10", "Sarah Jane", "Especiais 2023", etc.
    val type: MediaType,
    val description: String,
    val longDescription: String,
    val url: String,
    val imageUrl: String,
    val duration: String = "",
    val year: String = "",
    val extras: String = ""
)

enum class MediaType {
    EPISODE,
    MOVIE,
    SPIN_OFF_SEASON,
    FOLDER,
    SPECIAL
}

data class SeasonFolder(
    val number: Int,
    val title: String,
    val url: String,
    val imageUrl: String = "https://files.catbox.moe/ebpbci.jpeg"
)

object DoctorData {
    val seasonFolders = listOf(
        SeasonFolder(1, "1ª Temporada", "https://drive.google.com/drive/folders/1tipC1tw2x85ZZsvaqpeeM_H-sGeTKaTJ"),
        SeasonFolder(2, "2ª Temporada", "https://drive.google.com/drive/folders/1qipiTfMf_njXPeAh3N7Ai807OFjWYJpr"),
        SeasonFolder(3, "3ª Temporada", "https://drive.google.com/drive/folders/1u0N6scFNNxPaNABGHEojwQ3mOcJ6oyA"),
        SeasonFolder(4, "4ª Temporada", "https://drive.google.com/drive/folders/1mL7cWOpVyK5uUGdpJpBAuOf8OIY7kK3A"),
        SeasonFolder(5, "5ª Temporada", "https://drive.google.com/drive/folders/13-AfYtvvTqosPBWPtH1GUiYlnMRrPBCm"),
        SeasonFolder(6, "6ª Temporada", "https://drive.google.com/drive/folders/17Y8BdNH-kZ00rXyOdWOAH2UFOLHBP5M7"),
        SeasonFolder(7, "7ª Temporada", "https://drive.google.com/drive/folders/1Q6e1qnAeeKmAC8XNck5_B_qweOtvXDHF"),
        SeasonFolder(8, "8ª Temporada", "https://drive.google.com/drive/folders/17yrMj9hH16rsZtlyz2h8hE9iIbGO8P4q"),
        SeasonFolder(9, "9ª Temporada", "https://drive.google.com/drive/folders/117a3y45-WFqSlkufmdsrmlKfE2whJlUC"),
        SeasonFolder(10, "10ª Temporada", "https://drive.google.com/drive/folders/127jqXFzeXG_HR6mH5mq1SNKJ3iro-Fun"),
        SeasonFolder(11, "11ª Temporada", "https://drive.google.com/drive/folders/1N3kBIA-gZxtpl6cxQ0B5_V6ytqnz82wf"),
        SeasonFolder(12, "12ª Temporada", "https://drive.google.com/drive/folders/1ZJCohUzQF7dq4FBCkoMdgmqT3Jaaty0F"),
        SeasonFolder(13, "13ª Temporada", "https://drive.google.com/drive/folders/1VxsceYq6amXMHEZujxy0xAqUhSLHpUXX"),
        SeasonFolder(14, "14ª Temporada", "https://drive.google.com/drive/folders/1PtsYIZSOuXIkcS2BQotdUD8Tl_8YznsT"),
        SeasonFolder(15, "15ª Temporada", "https://drive.google.com/drive/folders/1VTTl8bWjPkCmq18CKytQzU_qqP3sgRa3")
    )

    val episodes = listOf(
        // === SEASON 10 ===
        MediaItem(
            id = "s10_ep3_p1",
            title = "Fronteira no Espaço (Parte 1)",
            category = "Série Clássica • Temp. 10",
            type = MediaType.EPISODE,
            description = "Uma série de ataques misteriosos coloca os impérios da Terra e de Draconia à beira de uma guerra devastadora.",
            longDescription = "Materializando-se em uma nave de carga da Terra no século XXVI, o Doutor e Jo são pegos em meio às tensões entre os impérios da Terra e de Draconia, uma guerra fria que está rapidamente se tornando quente. Com ambos os lados se acusando mutuamente de agressão, o Doutor suspeita que uma terceira parte possa estar envolvida.",
            url = "https://drive.google.com/file/d/1bO2DpmooWjC4HH2gDcpd_1IUupTK2kjc/view?usp=sharing",
            imageUrl = "https://files.catbox.moe/ebpbci.jpeg", // Season 10 generic poster
            duration = "25 min",
            year = "1973"
        ),
        MediaItem(
            id = "s10_ep3_p2",
            title = "Fronteira no Espaço (Parte 2)",
            category = "Série Clássica • Temp. 10",
            type = MediaType.EPISODE,
            description = "O Doutor e Jo enfrentam as conspirações secretas do Mestre e de seus mercenários Ogrons.",
            longDescription = "A situação se complica ainda mais quando o Mestre, velho inimigo do Doutor, revela seu envolvimento na trama, trabalhando com os Ogrons para provocar uma guerra entre os dois impérios de forma oculta. O Doutor precisará provar sua inocência e descobrir quem está manipulando ambos os lados antes que o conflito se torne inevitável.",
            url = "https://drive.google.com/file/d/1KWjKzNezyiAlOtKtELI-f_weDnZvSNHn/view?usp=drive_link",
            imageUrl = "https://files.catbox.moe/ebpbci.jpeg",
            duration = "25 min",
            year = "1973"
        ),
        MediaItem(
            id = "s10_ep5_p1",
            title = "Planeta dos Daleks (Parte 1)",
            category = "Série Clássica • Temp. 10",
            type = MediaType.EPISODE,
            description = "Após o confronto, o Doutor ferido chega ao planeta Spiridon, onde os Daleks arquitetam um terrível império oculto.",
            longDescription = "Continuação direta de Fronteira no Espaço. Jo ajuda o Doutor ferido a entrar na TARDIS, onde ele envia uma mensagem aos Senhores do Tempo antes de colapsar em coma. Eles são enviados para o hostil planeta florestal Spiridon.",
            url = "https://drive.google.com/file/d/1r1xCvznhsws3rjq5V0_AHlGcLfMT_ZT1/view?usp=sharing",
            imageUrl = "https://files.catbox.moe/ebpbci.jpeg",
            duration = "25 min",
            year = "1973"
        ),
        MediaItem(
            id = "s10_ep5_p2",
            title = "Planeta dos Daleks (Parte 2)",
            category = "Série Clássica • Temp. 10",
            type = MediaType.EPISODE,
            description = "O Doutor se junta aos Thals para deter um exército colossal de dez mil Daleks ocultos.",
            longDescription = "Os Thals e o Doutor descobrem que os Daleks estabeleceram uma base para roubar o poder de invisibilidade dos nativos Spiridons e têm um exército de dez mil Daleks mantidos em animação suspensa prontos para invasão. O Doutor planeja infiltrar-se e destruir os sistemas usando os vulcões gelados.",
            url = "https://drive.google.com/file/d/1qpU6VKjoqvUEbkXGT8o2zUhxX2yZ78Om/view?usp=sharing",
            imageUrl = "https://files.catbox.moe/ebpbci.jpeg",
            duration = "25 min",
            year = "1973"
        ),

        // === SEASON 12 ===
        MediaItem(
            id = "s12_ep1",
            title = "Robô (Robot)",
            category = "Série Clássica • Temp. 12",
            type = MediaType.EPISODE,
            description = "A estreia de Tom Baker! O Quarto Doutor investiga o roubo de planos de uma devastadora arma de desintegração.",
            longDescription = "Após se regenerar, o Quarto Doutor fica delirante sob os cuidados de Sarah Jane e da UNIT. Ele ajuda a investigar o roubo de planos para uma arma secreta, descobrindo que cientistas instruíram o robô K1 a roubar códigos de lançamento nuclear. Primeira aventura de Tom Baker estabelecendo seu tom icônico.",
            url = "https://drive.google.com/file/d/1_TAO4CznGXopmvneLG5ht2ltFHLAuFG3/view?usp=sharing",
            imageUrl = "https://files.catbox.moe/ebpbci.jpeg",
            duration = "1h 38m",
            year = "1974-1975"
        ),
        MediaItem(
            id = "s12_ep2",
            title = "A Arca Espacial (The Ark in Space)",
            category = "Série Clássica • Temp. 12",
            type = MediaType.EPISODE,
            description = "Na estação espacial Nerva, os últimos sobreviventes da Terra dormem. Mas eles não estão sozinhos.",
            longDescription = "O Doutor, Sarah e Harry chegam a Nerva em um futuro distante, descobrindo sobreviventes em animação suspensa. Os invasores Wirrn - uma terrível espécie de insetos do espaço - estão infiltrando-se para transformar a humanidade em fonte de alimento. Clássico memorável de suspense e ficção científica.",
            url = "https://drive.google.com/file/d/1Ck73rlIvdyKkRLQM9Eh4IKMc8MFrQdRK/view?usp=sharing",
            imageUrl = "https://files.catbox.moe/ebpbci.jpeg",
            duration = "1h 40m",
            year = "1975"
        ),
        MediaItem(
            id = "s12_ep3",
            title = "O Experimento Sontaran",
            category = "Série Clássica • Temp. 12",
            type = MediaType.EPISODE,
            description = "O Doutor enfrenta o Major Sontaran Styre, que realiza cruéis experimentos com astronautas humanos na Terra.",
            longDescription = "Os viajantes descem para a Terra pós-apocalíptica e encontram astronautas capturados pelo Major Styre. O Sontaran estuda a resistência física humana para preparar uma invasão militar. O Doutor o desafia para um combate físico decisivo.",
            url = "https://drive.google.com/file/d/1jGVO_A3uvG-HpSfgya73kVN0sd1siM8p/view?usp=sharing",
            imageUrl = "https://files.catbox.moe/ebpbci.jpeg",
            duration = "50 min",
            year = "1975"
        ),
        MediaItem(
            id = "s12_ep4_p1",
            title = "Gênese dos Daleks (Parte 1)",
            category = "Série Clássica • Temp. 12",
            type = MediaType.EPISODE,
            description = "Convocado a Skaro pelos Senhores do Tempo, o Doutor precisa impedir a criação de seus maiores inimigos.",
            longDescription = "Em uma das maiores histórias de Doctor Who, o Quarto Doutor, Sarah e Harry são enviados a Skaro antes do surgimento dos Daleks. Lá, descobrem a guerra de mil anos entre os Thals e Kaleds, e conhecem o terrível e brilhante cientista Davros, criador dos Daleks.",
            url = "https://drive.google.com/file/d/18ka-wvcslCs1xOljUwiW2CeEZomhE4uc/view?usp=sharing",
            imageUrl = "https://files.catbox.moe/ebpbci.jpeg",
            duration = "1h 15m",
            year = "1975"
        ),
        MediaItem(
            id = "s12_ep4_p2",
            title = "Gênese dos Daleks (Parte 2)",
            category = "Série Clássica • Temp. 12",
            type = MediaType.EPISODE,
            description = "O Doutor confronta Davros e enfrenta um dilema moral histórico: ele tem o direito de destruir os Daleks?",
            longDescription = "A trama alcança seu ápice com o Doutor debatendo moralidade e genocídio. Destruir os Daleks antes de sua criação salvaria bilhões, mas seria ético? Um retrato profundo e gótico sobre o nascimento da raça de mutantes de metal.",
            url = "https://drive.google.com/file/d/1wahmHap5k-GIQzbgd11VHci5JzQiy0aJ/view?usp=sharing",
            imageUrl = "https://files.catbox.moe/ebpbci.jpeg",
            duration = "1h 15m",
            year = "1975"
        ),
        MediaItem(
            id = "s12_ep5",
            title = "A Vingança dos Cybermen",
            category = "Série Clássica • Temp. 12",
            type = MediaType.EPISODE,
            description = "Os Cybermen planejam colidir a estação Nerva contra Voga, o Planeta de Ouro, letal para sua raça.",
            longDescription = "Retornando à Estação Nerva, os viajantes descobrem uma infestação mortal causada por Cybermats. Os Cybermen de metal buscam a destruição total de Voga, o planeta de ouro, por ser seu maior ponto fraco. O Doutor luta contra o traidor Kellman para salvar o planeta.",
            url = "https://drive.google.com/file/d/1h6dJk01RjyeFQF8igtbBpazLCHOPf7pj/view?usp=sharing",
            imageUrl = "https://files.catbox.moe/ebpbci.jpeg",
            duration = "1h 40m",
            year = "1975"
        ),

        // === SPIN-OFFS ===
        // Sarah Jane's Alien Files
        MediaItem(
            id = "sj_af_1",
            title = "Sarah Jane's Alien Files - Ep 1",
            category = "Spin-Off • Sarah Jane",
            type = MediaType.SPECIAL,
            description = "Rani e Clyde organizam arquivos sobre perigosas ameaças espaciais no computador Sr. Smith.",
            longDescription = "Fichas secretas criadas pelos companheiros de Sarah Jane para catalogar ameaças alienígenas encontradas e proteger a Terra caso algo aconteça à jornalista.",
            url = "https://drive.google.com/file/d/1XP-7fk_Ua6w97OQkgzLWpIi3io-LKgLC/view?usp=sharing",
            imageUrl = "https://files.catbox.moe/9ia7ps.png",
            duration = "27 min",
            year = "2010"
        ),
        MediaItem(
            id = "sj_af_2",
            title = "Sarah Jane's Alien Files - Ep 2",
            category = "Spin-Off • Sarah Jane",
            type = MediaType.SPECIAL,
            description = "Segunda parte do banco de dados extraterrestre, compilando dados secretos de espécies galácticas.",
            longDescription = "Clyde e Rani continuam catalogando arquivos secretos sobre novos invasores, detalhando suas fraquezas e táticas de defesa.",
            url = "https://drive.google.com/file/d/1bW-GXh3zgK37Hy38PzIVRacuk-auiI8j/view?usp=sharing",
            imageUrl = "https://files.catbox.moe/9ia7ps.png",
            duration = "27 min",
            year = "2010"
        ),
        MediaItem(
            id = "sj_af_3",
            title = "Sarah Jane's Alien Files - Ep 3",
            category = "Spin-Off • Sarah Jane",
            type = MediaType.SPECIAL,
            description = "Arquivos detalhados de encontros alienígenas cruciais com invasores sombrios.",
            longDescription = "Mais inteligência alienígena compilada no supercomputador Smith para garantir que heróis herdeiros saibam como revidar as ameaças.",
            url = "https://drive.google.com/file/d/1uGvOFcRIiP65I_XAzdUBIIwU-e-gljnu/view?usp=sharing",
            imageUrl = "https://files.catbox.moe/9ia7ps.png",
            duration = "27 min",
            year = "2010"
        ),
        MediaItem(
            id = "sj_af_4",
            title = "Sarah Jane's Alien Files - Ep 4",
            category = "Spin-Off • Sarah Jane",
            type = MediaType.SPECIAL,
            description = "Análise tática detalhada sobre monstros e perigos cósmicos arquivados por Clyde.",
            longDescription = "Dossiê tático sobre os perigosos monstros e as invasões estelares mais tensas solucionadas por Sarah Jane Smith.",
            url = "https://drive.google.com/file/d/1Hrh9NmTNk84wVa3NEHhZz-ByfYQ4blW0/view?usp=sharing",
            imageUrl = "https://files.catbox.moe/9ia7ps.png",
            duration = "27 min",
            year = "2010"
        ),
        MediaItem(
            id = "sj_af_5",
            title = "Sarah Jane's Alien Files - Ep 5",
            category = "Spin-Off • Sarah Jane",
            type = MediaType.SPECIAL,
            description = "Registros vitais sobre as fraquezas ocultas das espécies invasoras mais agressivas.",
            longDescription = "Dados cruciais detalhando espécies hostis e táticas rápidas de contenção em áreas metropolitanas.",
            url = "https://drive.google.com/file/d/1AhKqeHVSugiJFMqFMdz5EhL5-9jHpBta/view?usp=sharing",
            imageUrl = "https://files.catbox.moe/9ia7ps.png",
            duration = "27 min",
            year = "2010"
        ),
        MediaItem(
            id = "sj_af_6",
            title = "Sarah Jane's Alien Files - Ep 6",
            category = "Spin-Off • Sarah Jane",
            type = MediaType.SPECIAL,
            description = "O último arquivo alienígena, concluindo os registros para a defesa contínua do planeta.",
            longDescription = "Episódio final da antologia documental de compilação tática alienígena realizada pelos jovens defensores da Terra.",
            url = "https://drive.google.com/file/d/1CfUp5nlGzU92pUDAwcxA8_tylYjiJ-Xa/view?usp=sharing",
            imageUrl = "https://files.catbox.moe/9ia7ps.png",
            duration = "27 min",
            year = "2010"
        ),

        // Torchwood
        MediaItem(
            id = "tw_s1",
            title = "Torchwood - 1ª Temporada",
            category = "Spin-Off • Torchwood",
            type = MediaType.SPIN_OFF_SEASON,
            description = "A série adulta derivada de Doctor Who, focada no Capitão Jack Harkness e na equipe de defesa em Cardiff.",
            longDescription = "Acompanhe a equipe secreta do Instituto Torchwood de Cardiff lutando contra ameaças alienígenas de forma mais madura e intensa. Primeira temporada completa legendada.",
            url = "https://mahblue6.blogspot.com/2020/02/torchwood-1-temporada-legendada.html",
            imageUrl = "https://files.catbox.moe/hnixyi.png",
            duration = "13 episódios",
            year = "2006"
        ),
        MediaItem(
            id = "tw_s2",
            title = "Torchwood - 2ª Temporada",
            category = "Spin-Off • Torchwood",
            type = MediaType.SPIN_OFF_SEASON,
            description = "Jack Harkness retorna para liderar o Torchwood contra novas ameaças, anomalias temporais e traições.",
            longDescription = "Pasta no Google Drive contendo toda a emocionante segunda temporada legendada da equipe de investigação paranormal.",
            url = "https://drive.google.com/drive/folders/1u-f74z9jtNNh0yUe4XeR6GR7bx70X1TD?usp=sharing",
            imageUrl = "https://files.catbox.moe/hnixyi.png",
            duration = "13 episódios",
            year = "2008"
        ),
        MediaItem(
            id = "tw_s3",
            title = "Torchwood - 3ª Temporada",
            category = "Spin-Off • Torchwood",
            type = MediaType.SPIN_OFF_SEASON,
            description = "Children of Earth: A espetacular e trágica minissérie onde a humanidade deve enfrentar alienígenas exigindo suas crianças.",
            longDescription = "Considerada uma das obras primas do universo de Doctor Who, Torchwood: Children of Earth é um suspense político-social de alto impacto sobre o sacrifício moral da Terra.",
            url = "https://mahblue6.blogspot.com/2020/02/torchwood-3-temporada-legendada.html",
            imageUrl = "https://files.catbox.moe/hnixyi.png",
            duration = "5 episódios",
            year = "2009"
        ),
        MediaItem(
            id = "tw_s4",
            title = "Torchwood - 4ª Temporada",
            category = "Spin-Off • Torchwood",
            type = MediaType.SPIN_OFF_SEASON,
            description = "Miracle Day: De repente, ninguém no mundo morre. O crescimento populacional e a política ameaçam a sociedade.",
            longDescription = "Jack Harkness (o único mortal) e Gwen Cooper correm contra conspirações mundiais na última e intensa temporada da série, Miracle Day.",
            url = "https://mahblue6.blogspot.com/2020/02/torchwood-4-temporada-legendada.html",
            imageUrl = "https://files.catbox.moe/hnixyi.png",
            duration = "10 episódios",
            year = "2011"
        ),

        // === ESPECIAIS E BÔNUS ===
        MediaItem(
            id = "sp_evil_daleks",
            title = "The Evil of the Daleks - Animação",
            category = "Especiais • Animações",
            type = MediaType.SPECIAL,
            description = "A espetacular recriação animada do arco clássico perdido de 1967 com o Segundo Doutor.",
            longDescription = "Primeira aparição do Imperador Dalek! Esse arco clássico foi inteiramente apagado dos arquivos da BBC nos anos 1960. Essa espetacular animação reconstrói a incrível história através dos áudios originais preservados por fãs.",
            url = "https://drive.google.com/drive/folders/1n5HHdB8VokzkCv5CqDJxq8nqgUTsnm5w?usp=sharing",
            imageUrl = "https://files.catbox.moe/s9hgn6.jpg",
            duration = "7 partes",
            year = "2021 (Orig. 1967)",
            extras = "Curiosidade:Timothy Combe recebeu uma ligação direta de Sydney Newman no fim das gravações dizendo 'Não mate os Daleks!' para que pudessem retornar futuramente."
        ),
        MediaItem(
            id = "sp_adventure_time",
            title = "Uma Aventura no Espaço e Tempo",
            category = "Especiais • Filmes",
            type = MediaType.MOVIE,
            description = "O brilhante filme dramatizado retratando a criação, as lutas e o nascimento de Doctor Who em 1963.",
            longDescription = "Filme especial de 50 anos escrito por Mark Gatiss, estrelando David Bradley como William Hartnell. Retrata de forma emocionante o surgimento do herói de cabine telefônica pelas mentes de Sydney Newman e Verity Lambert, a primeira produtora mulher da BBC dramática.",
            url = "https://drive.google.com/file/d/1WA-0qMUT-gy2hoQj0HCuN1gUf6g-BDbl/view?usp=sharing",
            imageUrl = "https://files.catbox.moe/3a11qz.jpg",
            duration = "1h 23m",
            year = "2013",
            extras = "Dramatização impecável com David Bradley revivendo com lágrimas e orgulho o papel do Primeiro Doutor."
        ),

        // Especiais 2023
        MediaItem(
            id = "sp_2023_star_beast",
            title = "Especial 1: A Besta Estelar",
            category = "Especiais • 60 Anos (2023)",
            type = MediaType.SPECIAL,
            description = "O Décimo Quarto Doutor e Donna Noble se reencontram em meio a uma ameaça fofa porém mortal.",
            longDescription = "David Tennant e Catherine Tate retornam para celebrar os 60 anos! Uma nave cai em Londres contendo a criatura Meep, que está sendo caçada pelos cruéis guerreiros Wrarth. O Doutor precisa proteger a Terra e lidar com as memórias apagadas de Donna que podem matá-la.",
            url = "https://drive.google.com/drive/folders/1jIhkoHIbuqcSKbdk4-lfugs-FILTQHux?usp=sharing",
            imageUrl = "https://files.catbox.moe/47bnqg.jpg",
            duration = "57 min",
            year = "2023"
        ),
        MediaItem(
            id = "sp_2023_wild_blue",
            title = "Especial 2: Wild Blue Yonder",
            category = "Especiais • 60 Anos (2023)",
            type = MediaType.SPECIAL,
            description = "Presos no limite do universo, o Doutor e Donna enfrentam cópias de si mesmos sádicas e disformes.",
            longDescription = "A TARDIS defeituosa arremessa o Doutor e Donna para o limite absoluto do universo em uma nave silenciosa e abandonada. Eles devem jogar um terrível jogo mental com as 'Não-Coisas' que copiam suas formas físicas de maneira grotesca.",
            url = "https://drive.google.com/drive/folders/1IKGYmE0H2Sk8iXgG0qAZdS6_ihaPeLuD",
            imageUrl = "https://files.catbox.moe/q690wm.jpg",
            duration = "54 min",
            year = "2023",
            extras = "Última aparição póstuma de Bernard Cribbins como o adorado vovô Wilfred Mott."
        ),
        MediaItem(
            id = "sp_2023_giggle",
            title = "Especial 3: A Risada (The Giggle)",
            category = "Especiais • 60 Anos (2023)",
            type = MediaType.SPECIAL,
            description = "Uma risada de fantoche enlouquece a raça humana, trazendo o perigoso retorno do Fabricante de Brinquedos.",
            longDescription = "O Doutor e Donna lutam junto com a UNIT contra o Toymaker (Neil Patrick Harris), um poderoso ser interdimensional que trata a realidade como jogo. O Doutor enfrenta seu destino na primeira bi-regeneração da história da série.",
            url = "https://drive.google.com/drive/folders/1277lXpRMPdbGFCb-v-6i8wn2jvmV07LM?usp=sharing",
            imageUrl = "https://files.catbox.moe/fxit28.jpg",
            duration = "1h 01m",
            year = "2023"
        )
    )
}
