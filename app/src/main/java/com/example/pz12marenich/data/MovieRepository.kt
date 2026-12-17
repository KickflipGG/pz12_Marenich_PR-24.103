package com.example.pz12marenich.data

import androidx.compose.runtime.mutableStateListOf
import com.example.pz12marenich.R
import com.example.pz12marenich.model.Movie

/**
 * Репозиторий каталога фильмов и общего списка избранного.
 * Избранное хранится в наблюдаемом состоянии, поэтому все экраны обновляются автоматически.
 *
 * Создан: 17-12-2026
 * Автор: Участник №1
 */
object MovieRepository {

    val movies: List<Movie> = listOf(
        Movie(
            id = 1,
            title = "Побег из Шоушенка",
            year = 1994,
            rating = 9.3,
            genre = "драма",
            description = "Банкир Энди Дюфрейн осужден за убийство жены и ее любовника. В стенах тюрьмы Шоушенк он находит друзей и надежду, которая помогает ему не сломаться и однажды совершить побег.",
            imageRes = R.drawable.poster_shawshank
        ),
        Movie(
            id = 2,
            title = "Зелёная миля",
            year = 1999,
            rating = 9.1,
            genre = "драма",
            description = "Начальник тюремного блока Пол Эджкомб сталкивается с заключенным Джоном Коффи, обладающим удивительным даром исцеления. История о милосердии, вере и цене человечности.",
            imageRes = R.drawable.poster_green_mile
        ),
        Movie(
            id = 3,
            title = "Начало",
            year = 2010,
            rating = 8.8,
            genre = "фантастика, триллер",
            description = "Вор Дом Кобб умеет проникать в сны людей и похищать идеи. Теперь ему поручают невозможное — внедрить идею в подсознание наследника крупной корпорации.",
            imageRes = R.drawable.poster_inception
        ),
        Movie(
            id = 4,
            title = "Матрица",
            year = 1999,
            rating = 8.7,
            genre = "фантастика, боевик",
            description = "Хакер Нео узнает, что привычный мир — лишь виртуальная симуляция. Вместе с Морфеусом и Тринити он вступает в борьбу с машинами за свободу человечества.",
            imageRes = R.drawable.poster_matrix
        ),
        Movie(
            id = 5,
            title = "Интерстеллар",
            year = 2014,
            rating = 8.6,
            genre = "фантастика, драма",
            description = "Когда Земле грозит гибель, бывший пилот Купер отправляется в путешествие через червоточину на поиски нового дома для человечества. История о науке, любви и времени.",
            imageRes = R.drawable.poster_interstellar
        ),
        Movie(
            id = 6,
            title = "Остров проклятых",
            year = 2010,
            rating = 8.6,
            genre = "триллер, детектив",
            description = "Маршал Тедди Дэниелс расследует исчезновение пациентки в больнице для душевнобольных преступников. Чем глубже он копает, тем сильнее сомневается в собственных выводах.",
            imageRes = R.drawable.poster_shutter_island
        ),
        Movie(
            id = 7,
            title = "Джентльмены",
            year = 2019,
            rating = 8.5,
            genre = "криминал, комедия",
            description = "Американский эмиссар Майк Пирсон приезжает в Лондон, чтобы выкупить империю марихуаны у легендарного Микки Пирсона. Вокруг сделки закручивается целая цепочка интриг.",
            imageRes = R.drawable.poster_gentlemen
        ),
        Movie(
            id = 8,
            title = "1+1",
            year = 2011,
            rating = 8.8,
            genre = "драма, комедия",
            description = "Аристократ-квадриплегик Филипп нанимает сиделкой Дрисса — выходца из неблагополучного района. Два совершенно разных человека становятся настоящими друзьями.",
            imageRes = R.drawable.poster_untouchable
        )
    )

    /** Идентификаторы фильмов, добавленных в избранное. */
    val favorites = mutableStateListOf<Int>()

    /**
     * Находит фильм по идентификатору.
     *
     * @param id идентификатор фильма
     * @return фильм или null, если такого нет
     */
    fun getById(id: Int): Movie? = movies.firstOrNull { it.id == id }

    /**
     * Добавляет фильм в избранное или убирает его оттуда.
     *
     * @param id идентификатор фильма
     */
    fun toggleFavorite(id: Int) {
        if (favorites.contains(id)) favorites.remove(id) else favorites.add(id)
    }

    /**
     * Проверяет, находится ли фильм в избранном.
     *
     * @param id идентификатор фильма
     */
    fun isFavorite(id: Int): Boolean = favorites.contains(id)
}
