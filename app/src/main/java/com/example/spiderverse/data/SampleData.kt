package com.example.spiderverse.data

import androidx.annotation.DrawableRes
import com.example.spiderverse.R

/** Персонаж паучьей вселенной. */
data class Character(
    val id: String,
    val name: String,
    val alias: String,        // псевдоним и вселенная, например «Человек-паук • Земля-616»
    @param:DrawableRes val photo: Int,
    @param:DrawableRes val detailImage: Int = photo,  // крупный кадр для карточки персонажа
    val bio: String,
    val abilities: List<String>,
    val relations: String,
    val appearances: List<Appearance>
)

/** Появление персонажа в комиксе. */
data class Appearance(
    val title: String,
    val subtitle: String   // например «Первое появление • 1962»
)

/** Выпуск комикса. */
data class Comic(
    val id: String,
    val title: String,        // полное название выпуска для списка
    val shortTitle: String,   // короткое название для экрана выпуска
    val series: String,       // серия в верхнем регистре — надзаголовок карточки выпуска
    val seriesTitle: String,  // то же название в обычном регистре — строка «Серия» на экране выпуска
    val issue: String,        // «Выпуск №1»
    val year: String,
    val authors: String,
    val artist: String,
    val description: String,  // краткое описание для списка
    val annotation: String,   // полный текст для экрана выпуска
    val rating: String,
    @param:DrawableRes val cover: Int
)

/** Фильм или мультсериал. */
data class Film(
    val id: String,
    val title: String,          // короткое название для сетки
    val fullTitle: String = title,  // полное название для карточки фильма
    val year: String,
    val genre: String,        // «АНИМАЦИЯ • 1 Ч 57 МИН»
    val directors: String,
    val actors: String,
    val studio: String,
    val plot: String,
    val rating: String,
    @param:DrawableRes val poster: Int
)

/**
 * Универсальная карточка для экранов «Поиск» и «Избранное»:
 * в макете здесь в одном списке соседствуют персонажи, комиксы и фильмы.
 */
data class CatalogItem(
    val id: String,
    val title: String,
    val meta: String,          // «Персонаж • Земля-65»
    val description: String,
    @param:DrawableRes val image: Int,
    val kind: ItemKind,
    val keywords: String = ""
)

/** Тип элемента — используется для фильтров «Все / Персонажи / Комиксы / Фильмы». */
enum class ItemKind { CHARACTER, COMIC, FILM, SERIES }

/** Справочные данные, поставляемые вместе с приложением. */
object SampleData {


    val abilityDescriptions = mapOf(
        "Паучье чутьё" to "Предупреждает об опасности до того, как герой увидит её источник.",
        "Сила" to "Позволяет удерживать тяжёлые конструкции и освобождать людей из-под завалов.",
        "Ловкость" to "Помогает уклониться от удара и поменять направление прямо в прыжке.",
        "Паутина" to "Нить служит страховкой при падении, опорой для раскачивания и сетью для захвата.",
        "Маскировка" to "Позволяет скрыться из поля зрения и выбрать момент для неожиданного манёвра.",
        "Веном-удар" to "Майлз накапливает биоэлектрический заряд и высвобождает его при касании.",
        "Боевые искусства" to "Приёмы ближнего боя помогают вывести противника из равновесия точным движением.",
        "Когти" to "Цепляются за поверхность и дают дополнительную опору при лазании.",
        "Симбиот" to "Живой костюм меняет форму и вытягивает отростки, которыми Веном хватает предметы.",
        "Регенерация" to "Повреждённые ткани восстанавливаются быстрее, чем у обычного человека.",
        "Щупальца" to "Четыре механические руки действуют независимо и могут поднять самого Октавиуса над землёй.",
        "Интеллект" to "Инженерные знания помогают создавать устройства и рассчитывать действия соперника.",
        "Песчаная форма" to "Флинт пропускает удар сквозь тело, рассеивая песок, а затем собирается обратно.",
        "Разряд" to "Электро направляет накопленную энергию в виде электрической дуги.",
        "Накопление заряда" to "Контакт с источником электричества пополняет запас энергии Макса.",
        "Иллюзии" to "Проекторы, дым и звук заставляют цель видеть препятствия, которых рядом нет.",
        "Полёт" to "Летательное устройство помогает перейти от воздушной погони к атаке с высоты.",
        "Выслеживание" to "Крэйвен замечает следы передвижения цели и предсказывает её маршрут.",
        "Акробатика" to "Фелиция балансирует на узких карнизах и перепрыгивает с крыши на крышу.",
        "Броня" to "Плотная оболочка защищает тело Носорога от ударов во время разбега."
    )

    val characters = listOf(
        Character(
            id = "char_peter",
            name = "Питер Паркер",
            alias = "Человек-паук • Земля-616",
            photo = R.drawable.char_peter,
            detailImage = R.drawable.hero_peter,
            bio = "После укуса радиоактивного паука Питер получил необычные силы. " +
                "Он защищает Нью-Йорк, совмещая жизнь героя с работой фотографа и учёного.",
            abilities = listOf("Паучье чутьё", "Сила", "Ловкость", "Паутина"),
            relations = "Мэри Джейн Уотсон • Майлз Моралес • Мстители",
            appearances = listOf(
                Appearance("Amazing Fantasy №15", "Первое появление • 1962"),
                Appearance("The Amazing Spider-Man", "Основная серия • 1963")
            )
        ),
        Character(
            id = "char_miles",
            name = "Майлз Моралес",
            alias = "Человек-паук • Земля-1610",
            photo = R.drawable.char_miles,
            bio = "Юный герой из Бруклина, который продолжил дело Человека-паука. " +
                "Умеет становиться невидимым и наносить электрические удары.",
            abilities = listOf("Маскировка", "Веном-удар", "Ловкость"),
            relations = "Гвен Стейси • Питер Паркер • Ганке",
            appearances = listOf(
                Appearance("Ultimate Comics: Spider-Man №1", "Первое появление • 2011"),
                Appearance("Spider-Verse", "Кроссовер • 2014")
            )
        ),
        Character(
            id = "char_gwen",
            name = "Гвен Стейси",
            alias = "Призрак-паук • Земля-65",
            photo = R.drawable.char_gwen,
            bio = "Гвен Стейси из альтернативной вселенной, где паучьи способности " +
                "получила она, а не Питер Паркер. Участница Паучьего общества.",
            abilities = listOf("Ловкость", "Паутина", "Боевые искусства"),
            relations = "Майлз Моралес • Паучье общество",
            appearances = listOf(
                Appearance("Edge of Spider-Verse №2", "Первое появление • 2014"),
                Appearance("Spider-Gwen", "Сольная серия • 2015")
            )
        ),
        Character(
            id = "char_miguel",
            name = "Мигель О’Хара",
            alias = "Человек-паук 2099",
            photo = R.drawable.char_miguel,
            bio = "Генетик из будущего, получивший способности паука после эксперимента. " +
                "Основатель Паучьего общества и защитник канона вселенных.",
            abilities = listOf("Сила", "Когти", "Паутина"),
            relations = "Паучье общество • Лила",
            appearances = listOf(
                Appearance("Spider-Man 2099 №1", "Первое появление • 1992"),
                Appearance("Across the Spider-Verse", "Экранизация • 2023")
            )
        ),
        Character(
            id = "char_venom",
            name = "Веном",
            alias = "Эдди Брок • Земля-616",
            photo = R.drawable.char_venom,
            bio = "Симбиот, соединившийся с журналистом Эдди Броком. " +
                "Поначалу враг Человека-паука, позже — антигерой и защитник города.",
            abilities = listOf("Симбиот", "Сила", "Регенерация"),
            relations = "Человек-паук • Карнаж",
            appearances = listOf(
                Appearance("The Amazing Spider-Man №300", "Первое появление • 1988"),
                Appearance("Venom", "Сольная серия • 2018")
            )
        ),
        Character(
            id = "char_octopus",
            name = "Доктор Осьминог",
            alias = "Отто Октавиус",
            photo = R.drawable.char_octopus,
            bio = "Физик управляет четырьмя механическими щупальцами через нейронный интерфейс. Он собирает Зловещую шестёрку, чтобы победить Человека-паука.",
            abilities = listOf("Щупальца", "Интеллект"),
            relations = "Зловещая шестёрка",
            appearances = listOf(Appearance("The Amazing Spider-Man №3", "Первое появление"))
        ),
        Character(
            id = "char_sandman",
            name = "Песочный человек",
            alias = "Флинт Марко",
            photo = R.drawable.char_sandman,
            bio = "После аварии тело беглеца смешалось с песком. Он может рассыпаться на песчинки и снова собираться в человеческую фигуру.",
            abilities = listOf("Песчаная форма", "Сила"),
            relations = "Зловещая шестёрка",
            appearances = listOf(Appearance("The Amazing Spider-Man №4", "Первое появление"))
        ),
        Character(
            id = "char_electro",
            name = "Электро",
            alias = "Макс Диллон",
            photo = R.drawable.char_electro,
            bio = "Электромонтёр получил власть над электричеством после удара молнии. Городская электросеть служит ему источником энергии.",
            abilities = listOf("Разряд", "Накопление заряда"),
            relations = "Доктор Осьминог",
            appearances = listOf(Appearance("The Amazing Spider-Man №9", "Первое появление"))
        ),
        Character(
            id = "char_mysterio",
            name = "Мистерио",
            alias = "Квентин Бек",
            photo = R.drawable.char_mysterio,
            bio = "Мастер киноэффектов использует сценические трюки, чтобы заставить противника сомневаться в собственных глазах.",
            abilities = listOf("Иллюзии", "Маскировка"),
            relations = "Зловещая шестёрка",
            appearances = listOf(Appearance("The Amazing Spider-Man №13", "Первое появление"))
        ),
        Character(
            id = "char_vulture",
            name = "Стервятник",
            alias = "Эдриан Тумс",
            photo = R.drawable.char_vulture,
            bio = "Инженер создал крылатую упряжь и превратил крыши Нью-Йорка в свою территорию.",
            abilities = listOf("Полёт", "Интеллект"),
            relations = "Зловещая шестёрка",
            appearances = listOf(Appearance("The Amazing Spider-Man №2", "Первое появление"))
        ),
        Character(
            id = "char_goblin",
            name = "Зелёный гоблин",
            alias = "Норман Озборн",
            photo = R.drawable.char_goblin,
            bio = "Промышленник Озборн использует экспериментальную формулу и глайдер, чтобы преследовать Питера Паркера.",
            abilities = listOf("Полёт", "Сила"),
            relations = "Гарри Озборн",
            appearances = listOf(Appearance("The Amazing Spider-Man №14", "Первое появление"))
        ),
        Character(
            id = "char_lizard",
            name = "Ящер",
            alias = "Курт Коннорс",
            photo = R.drawable.char_lizard,
            bio = "Исследуя восстановление конечностей у рептилий, биолог испытал сыворотку на себе и превратился в Ящера.",
            abilities = listOf("Регенерация", "Когти"),
            relations = "Питер Паркер",
            appearances = listOf(Appearance("The Amazing Spider-Man №6", "Первое появление"))
        ),
        Character(
            id = "char_kraven",
            name = "Крэйвен-охотник",
            alias = "Сергей Кравинов",
            photo = R.drawable.char_kraven,
            bio = "Следопыт считает победу над Человеком-пауком главным испытанием своего охотничьего мастерства.",
            abilities = listOf("Выслеживание", "Ловкость"),
            relations = "Хамелеон",
            appearances = listOf(Appearance("The Amazing Spider-Man №15", "Первое появление"))
        ),
        Character(
            id = "char_cat",
            name = "Чёрная кошка",
            alias = "Фелиция Харди",
            photo = R.drawable.char_cat,
            bio = "Воровка и акробатка действует на крышах города. В разных историях она соперничает с Человеком-пауком или помогает ему.",
            abilities = listOf("Акробатика", "Маскировка"),
            relations = "Питер Паркер",
            appearances = listOf(Appearance("The Amazing Spider-Man №194", "Первое появление"))
        ),
        Character(
            id = "char_rhino",
            name = "Носорог",
            alias = "Алексей Сицевич",
            photo = R.drawable.char_rhino,
            bio = "Бронированный костюм превращает Сицевича в живой таран. Паук побеждает его, меняя направление в последний момент.",
            abilities = listOf("Броня", "Сила"),
            relations = "Человек-паук",
            appearances = listOf(Appearance("The Amazing Spider-Man №41", "Первое появление"))
        )
    )

    val comics = listOf(
        Comic(
            id = "comic_amazing",
            title = "The Amazing Spider-Man №1",
            shortTitle = "Великая сила",
            series = "THE AMAZING SPIDER-MAN",
            seriesTitle = "The Amazing Spider-Man",
            issue = "Выпуск №1",
            year = "1963",
            authors = "Стэн Ли",
            artist = "Стив Дитко",
            description = "Начало легендарной сольной серии Питера Паркера.",
            annotation = "Питер Паркер начинает самостоятельную жизнь супергероя. " +
                "Ему предстоит остановить Хамелеона, помочь команде Фантастической четвёрки " +
                "и понять цену собственной ответственности.",
            rating = "8,7 / 10",
            cover = R.drawable.comic_amazing
        ),
        Comic(
            id = "comic_ultimate",
            title = "Ultimate Spider-Man №1",
            shortTitle = "Новый герой",
            series = "ULTIMATE SPIDER-MAN",
            seriesTitle = "Ultimate Spider-Man",
            issue = "Выпуск №1",
            year = "2000",
            authors = "Брайан Майкл Бендис",
            artist = "Марк Багли",
            description = "Современное переосмысление истории Человека-паука.",
            annotation = "Новая версия истории Питера Паркера в обновлённой вселенной Ultimate. " +
                "Школьник получает силы паука и впервые сталкивается с Зелёным гоблином.",
            rating = "9,0 / 10",
            cover = R.drawable.comic_ultimate
        ),
        Comic(
            id = "comic_verse",
            title = "Spider-Verse",
            shortTitle = "Паучьи миры",
            series = "SPIDER-VERSE",
            seriesTitle = "Spider-Verse",
            issue = "Выпуск №1",
            year = "2014",
            authors = "Дэн Слотт",
            artist = "Оливье Куапель",
            description = "Пауки из разных миров объединяются против общего врага.",
            annotation = "Наследники собираются уничтожить пауков во всех вселенных. " +
                "Питер Паркер собирает команду героев из разных миров, чтобы дать отпор.",
            rating = "9,4 / 10",
            cover = R.drawable.comic_spiderverse
        ),
        Comic(
            id = "comic_miles",
            title = "Майлз Моралес: Начало",
            shortTitle = "Майлз Моралес",
            series = "ULTIMATE COMICS: SPIDER-MAN",
            seriesTitle = "Ultimate Comics: Spider-Man",
            issue = "Выпуск №1",
            year = "2011",
            authors = "Бендис, Пичелли",
            artist = "Сара Пичелли",
            description = "Первое большое приключение нового Человека-паука.",
            annotation = "Майлз Моралес получает способности паука в мире, где Питер Паркер погиб. " +
                "Он учится быть героем и берёт на себя ответственность за город.",
            rating = "8,9 / 10",
            cover = R.drawable.comic_miles
        ),
        Comic(
            id = "asm_3",
            title = "The Amazing Spider-Man №3",
            shortTitle = "Четыре механические руки",
            series = "THE AMAZING SPIDER-MAN",
            seriesTitle = "The Amazing Spider-Man",
            issue = "Выпуск №3",
            year = "1963",
            authors = "Стэн Ли",
            artist = "Стив Дитко",
            description = "Питер впервые сталкивается с доктором Октавиусом.",
            annotation = "Питер впервые сталкивается с доктором Октавиусом. После поражения ему приходится решать, готов ли он вернуться к жизни героя.",
            rating = "",
            cover = R.drawable.asm_3
        ),
        Comic(
            id = "asm_4",
            title = "The Amazing Spider-Man №4",
            shortTitle = "Песочный человек",
            series = "THE AMAZING SPIDER-MAN",
            seriesTitle = "The Amazing Spider-Man",
            issue = "Выпуск №4",
            year = "1963",
            authors = "Стэн Ли",
            artist = "Стив Дитко",
            description = "Флинт Марко скрывается в школе Питера.",
            annotation = "Флинт Марко скрывается в школе Питера. Одной силы мало, чтобы удержать противника, который рассыпается на песчинки.",
            rating = "",
            cover = R.drawable.asm_4
        ),
        Comic(
            id = "asm_9",
            title = "The Amazing Spider-Man №9",
            shortTitle = "Электро",
            series = "THE AMAZING SPIDER-MAN",
            seriesTitle = "The Amazing Spider-Man",
            issue = "Выпуск №9",
            year = "1964",
            authors = "Стэн Ли",
            artist = "Стив Дитко",
            description = "Грабитель с электрическими способностями ставит под угрозу город.",
            annotation = "Грабитель с электрическими способностями ставит под угрозу город. Питер ищет способ приблизиться к нему, не получив разряд.",
            rating = "",
            cover = R.drawable.asm_9
        ),
        Comic(
            id = "asm_13",
            title = "The Amazing Spider-Man №13",
            shortTitle = "Дебют Мистерио",
            series = "THE AMAZING SPIDER-MAN",
            seriesTitle = "The Amazing Spider-Man",
            issue = "Выпуск №13",
            year = "1964",
            authors = "Стэн Ли",
            artist = "Стив Дитко",
            description = "Загадочный борец с преступностью обвиняет Человека-паука в ограблениях.",
            annotation = "Загадочный борец с преступностью обвиняет Человека-паука в ограблениях. Питер разбирается, каким образом подделаны улики.",
            rating = "",
            cover = R.drawable.asm_13
        )
    )

    val films = listOf(
        Film(
            id = "film_2002",
            title = "Человек-паук",
            year = "2002",
            genre = "ФАНТАСТИКА • 2 Ч 1 МИН",
            directors = "Сэм Рэйми",
            actors = "Тоби Магуайр, Кирстен Данст, Уиллем Дефо",
            studio = "Columbia Pictures",
            plot = "Школьник Питер Паркер получает силы паука после укуса радиоактивного паука " +
                "и вступает в противостояние с Зелёным гоблином.",
            rating = "8,1",
            poster = R.drawable.film_2002
        ),
        Film(
            id = "film_2004",
            title = "Человек-паук 2",
            year = "2004",
            genre = "ФАНТАСТИКА • 2 Ч 7 МИН",
            directors = "Сэм Рэйми",
            actors = "Тоби Магуайр, Кирстен Данст, Альфред Молина",
            studio = "Columbia Pictures",
            plot = "Питер пытается совместить учёбу, работу и любовь, " +
                "пока город атакует Доктор Осьминог.",
            rating = "8,5",
            poster = R.drawable.film_2004
        ),
        Film(
            id = "film_2012",
            title = "Новый Человек-паук",
            year = "2012",
            genre = "ФАНТАСТИКА • 2 Ч 16 МИН",
            directors = "Марк Уэбб",
            actors = "Эндрю Гарфилд, Эмма Стоун, Рис Иванс",
            studio = "Columbia Pictures",
            plot = "Питер Паркер расследует исчезновение родителей и сталкивается с Ящером.",
            rating = "7,6",
            poster = R.drawable.film_2012
        ),
        Film(
            id = "film_2017",
            title = "Возвращение домой",
            fullTitle = "Человек-паук: Возвращение домой",
            year = "2017",
            genre = "ФАНТАСТИКА • 2 Ч 13 МИН",
            directors = "Джон Уоттс",
            actors = "Том Холланд, Майкл Китон, Зендея",
            studio = "Marvel Studios",
            plot = "Юный Питер Паркер возвращается в школу после битвы Мстителей " +
                "и пытается доказать, что готов к большим делам.",
            rating = "8,3",
            poster = R.drawable.film_2017
        ),
        Film(
            id = "film_2018",
            title = "Через вселенные",
            fullTitle = "Человек-паук: Через вселенные",
            year = "2018",
            genre = "АНИМАЦИЯ • 1 Ч 57 МИН",
            directors = "Боб Персичетти, Питер Рэмзи, Родни Ротман",
            actors = "Шамик Мур, Джейк Джонсон, Хейли Стайнфелд",
            studio = "Sony Pictures Animation",
            plot = "Подросток Майлз Моралес получает паучьи способности и встречает героев " +
                "из других измерений. Вместе им предстоит остановить Кингпина и вернуть " +
                "каждого в его вселенную.",
            rating = "9,2",
            poster = R.drawable.poster_verse
        ),

        Film(
            id = "film_2019",
            title = "Вдали от дома",
            fullTitle = "Человек-паук: Вдали от дома",
            year = "2019",
            genre = "ФАНТАСТИКА • 2 Ч 9 МИН",
            directors = "Джон Уоттс",
            actors = "Том Холланд, Зендея, Джейк Джилленхол",
            studio = "Marvel Studios",
            plot = "Класс Питера отправляется на каникулы в Европу. По просьбе Ника Фьюри " +
                "Питер объединяется с Мистерио, чтобы остановить загадочных стихийных существ.",
            rating = "",
            poster = R.drawable.film_2019
        ),
        Film(
            id = "film_2021",
            title = "Нет пути домой",
            fullTitle = "Человек-паук: Нет пути домой",
            year = "2021",
            genre = "ФАНТАСТИКА • 2 Ч 28 МИН",
            directors = "Джон Уоттс",
            actors = "Том Холланд, Зендея, Бенедикт Камбербэтч",
            studio = "Marvel Studios",
            plot = "Заклинание доктора Стрэнджа выходит из-под контроля, " +
                "и в мир Питера Паркера попадают злодеи из других вселенных.",
            rating = "8,8",
            poster = R.drawable.film_2021
        ),
        Film(
            id = "film_2007",
            title = "Человек-паук 3: Враг в отражении",
            year = "2007",
            genre = "ФАНТАСТИКА",
            directors = "Сэм Рэйми",
            actors = "Тоби Магуайр, Кирстен Данст, Томас Хейден Чёрч",
            studio = "Columbia Pictures",
            plot = "Чёрный костюм усиливает способности Питера и его гнев. Встреча с Песочным человеком заставляет героя пересмотреть своё представление о мести.",
            rating = "",
            poster = R.drawable.film_2007
        ),
        Film(
            id = "film_2014",
            title = "Новый Человек-паук: Высокое напряжение",
            year = "2014",
            genre = "ФАНТАСТИКА",
            directors = "Марк Уэбб",
            actors = "Эндрю Гарфилд, Эмма Стоун, Джейми Фокс",
            studio = "Columbia Pictures",
            plot = "Питер пытается сохранить отношения с Гвен, пока Электро осваивает свои силы, а Гарри Озборн ищет спасение от семейной болезни.",
            rating = "",
            poster = R.drawable.film_2014
        )
    ).sortedBy { it.year }


    val series = listOf(
        Film(
            id = "series_1994",
            title = "Человек-паук",
            year = "1994",
            genre = "АНИМАЦИЯ • 5 СЕЗОНОВ",
            directors = "Боб Ричардсон",
            actors = "Кристофер Дэниел Барнс, Сара Баллантайн, Эдвард Аснер",
            studio = "Marvel Films Animation",
            plot = "Питер Паркер защищает Нью-Йорк от Кингпина, Зелёного гоблина и других злодеев. " +
                "Ему приходится делить время между учёбой, работой фотографа и патрулированием города.",
            rating = "",
            poster = R.drawable.series_1994
        ),
        Film(
            id = "series_2012",
            title = "Совершенный Человек-паук",
            year = "2012",
            genre = "АНИМАЦИЯ • 4 СЕЗОНА",
            directors = "Алекс Сото и команда сериала",
            actors = "Дрейк Белл, Чи Макбрайд, Том Кенни",
            studio = "Marvel Animation",
            plot = "Ник Фьюри приглашает Питера Паркера пройти подготовку в Щ.И.Т.е. " +
                "Питер учится действовать вместе с другими юными супергероями.",
            rating = "",
            poster = R.drawable.search_series
        ),
        Film(
            id = "series_1967",
            title = "Человек-паук",
            year = "1967",
            genre = "АНИМАЦИЯ • 3 СЕЗОНА",
            directors = "Грант Симмонс, Ральф Бакши и другие",
            actors = "Пол Соулс, Пол Климен",
            studio = "Grantray-Lawrence Animation / Krantz Films",
            plot = "Юный фотограф Питер Паркер патрулирует Нью-Йорк. Первая анимационная экранизация знакомит зрителя с его двойной жизнью.",
            rating = "",
            poster = R.drawable.series_1967
        ),
        Film(
            id = "series_1999",
            title = "Непобедимый Человек-паук",
            year = "1999",
            genre = "АНИМАЦИЯ • 1 СЕЗОН",
            directors = "Патрик Арчибальд",
            actors = "Рино Романо, Джон Пейн",
            studio = "Saban Entertainment",
            plot = "Преследуя Венома и Карнажа, Питер отправляется на Антиземлю и попадает в конфликт между людьми и зверолюдьми.",
            rating = "",
            poster = R.drawable.series_1999
        ),
        Film(
            id = "series_2008",
            title = "Новые приключения Человека-паука",
            year = "2008",
            genre = "АНИМАЦИЯ • 2 СЕЗОНА",
            directors = "Виктор Кук и команда сериала",
            actors = "Джош Китон, Лейси Шабер",
            studio = "Adelaide Productions",
            plot = "Питер начинает новый учебный год, пытается найти подработку и учится справляться с последствиями своих решений в маске.",
            rating = "",
            poster = R.drawable.series_2008
        )
    ).sortedBy { it.year }

    val catalog: List<CatalogItem> = characters.map { character ->
        CatalogItem(
            character.id, character.name, character.alias, character.bio, character.photo,
            ItemKind.CHARACTER, "${character.relations} ${character.abilities.joinToString()}"
        )
    } + comics.map { comic ->
        CatalogItem(
            comic.id, comic.title, "${comic.year} • ${comic.authors}", comic.description,
            comic.cover, ItemKind.COMIC, "${comic.shortTitle} ${comic.seriesTitle} ${comic.artist}"
        )
    } + films.map { it.toCatalogItem(ItemKind.FILM) } + series.map { it.toCatalogItem(ItemKind.SERIES) }

    private fun Film.toCatalogItem(kind: ItemKind) = CatalogItem(
        id, fullTitle, "$year • $studio", plot, poster, kind, "$directors $actors $genre"
    )
}
