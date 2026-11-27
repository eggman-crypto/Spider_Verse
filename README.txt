Spider_Verse — проект Android Studio (Kotlin, Jetpack Compose)
==========================================================

Состав архива
-------------
- app/                    — модуль приложения: исходный код Kotlin, ресурсы, манифест, build.gradle.kts
- gradle/                 — Gradle wrapper (gradle-wrapper.jar, gradle-wrapper.properties) и каталог версий libs.versions.toml
- gradlew, gradlew.bat    — скрипты запуска Gradle
- build.gradle.kts        — корневой файл сборки
- settings.gradle.kts     — настройки проекта и репозиториев
- gradle.properties       — параметры Gradle/JVM
- .gitignore              — правила исключения для Git

Как открыть на другом ПК
------------------------
1. Распакуйте архив — получится папка Spider_Verse.
2. Установите актуальную Android Studio (поддерживающую AGP 9.4.1 и Gradle 9.6).
3. В Android Studio выберите File → Open и укажите папку Spider_Verse (именно её, не app).
4. Дождитесь Gradle Sync. При первом открытии Gradle 9.6.0 и JDK 25
   скачаются автоматически — нужен доступ в интернет.
5. Если появится ошибка «SDK location not found»: установите Android SDK
   (SDK Platform 37 и Build-Tools) через SDK Manager, затем создайте в корне
   проекта файл local.properties с одной строкой:

   sdk.dir=C\:\\Users\\<ВашеИмя>\\AppData\\Local\\Android\\Sdk

   Точный путь к SDK показан в Android Studio:
   Settings → Languages & Frameworks → Android SDK.
6. Нажмите Run ▶ «app» — проект запустится на эмуляторе или подключённом
   устройстве (minSdk 24, targetSdk 37).

Что не включено и почему
------------------------
- local.properties — содержит путь к SDK конкретного компьютера;
  Android Studio создаст его заново на новом ПК.
- build/, app/build/ — результаты сборки, создаются заново.
- .gradle/, .kotlin/ — кэши Gradle/Kotlin.
- .idea/ — локальные настройки IDE (содержат абсолютные пути).
- .git/ — история Git; для запуска проекта не требуется.

Все изображения и шрифты лежат в app/src/main/res, поэтому проект собирается
без дополнительных внешних файлов.

Версия 2.0
----------
Каталог работает офлайн. На первом экране можно выбрать гостевой режим
или создать локальный профиль. Избранное и заметки хранятся в SQLite (Room)
и принадлежат выбранному профилю. Тема и язык интерфейса сохраняются отдельно.
Материалы каталога доступны на русском.

Источники добавленных иллюстраций
--------------------------------
Вдали от дома — Marvel
https://www.marvel.com/articles/movies/spidey-swings-around-the-world-in-new-international-posters-for-spider-man-far-from-home
Человек-паук (1994) — TheTVDB
https://thetvdb.com/series/spider-man-1994

Изображения, добавленные в версии 2.2
------------------------------------
char_octopus — https://leagueofcomicgeeks.com/character/3907/otto-octavius
char_sandman — https://spiderman.marvelkids.com/characters/sandman
char_electro — https://leagueofcomicgeeks.com/character/3894/electro
char_mysterio — https://www.marvel.com/articles/games/marvels-spider-man-2-explained-who-is-mysterio-quentin-beck
char_vulture — https://leagueofcomicgeeks.com/character/3902/vulture
char_goblin — https://www.pinterest.com/pin/310326230555641277/
char_lizard — https://www.marvel.com/characters/lizard-curtis-connors/in-comics
char_kraven — https://leagueofcomicgeeks.com/character/1652/kraven-the-hunter
char_cat — https://leagueofcomicgeeks.com/character/1618/black-cat
char_rhino — https://mirkorpg.wordpress.com/2018/08/29/marvel-rhino/
film_2007 — https://www.sonypictures.com/movies/spiderman3
film_2014 — https://www.sonypictures.com/movies/theamazingspiderman2
series_1967 — https://www.imdb.com/title/tt0061301/mediaviewer/rm2097755648/
series_1999 — https://www.themoviedb.org/tv/10079-spider-man-unlimited/images/posters
series_2008 — https://www.cine.com/serie/el-espectacular-spider-man
asm_3 — https://www.veve.me/collectibles/en/comics/bbae7300-4d35-46e8-873d-7ca1f8996ff1
asm_4 — https://primecitycomics.com/products/1963-amazing-spider-man-4-fr-gd
asm_9 — https://medium.com/the-amazing-comic-book-reviews/the-amazing-spider-man-9-review-1901f5e6472
asm_13 — https://goldenapplecomics.com/products/amazing-spider-man-13-marvel-1964-vg-1st-mysterio-steve-ditko-stan-lee
