package com.regram.messenger

import org.telegram.messenger.LocaleController

/** Short lines for the notification Android requires while the app works in background. */
object Jokes {
    private val russian = arrayOf(
        "Колобок повесился.",
        "Оптимист учит китайский, пессимист ждёт сообщений.",
        "Жду сообщения. Как и ты ответа от неё.",
        "Программист лёг спать. Шутка.",
        "Работает — не трогай. Вот я и не трогаю.",
        "Сплю одним глазом.",
        "Здесь могла быть ваша гифка.",
        "99 багов в коде, поправил один — стало 127.",
        "Интернет есть, друзей проверяю.",
        "Кот прошёл по клавиатуре и стал тимлидом.",
        "Дедлайн вчера, настроение завтра.",
        "Тишина в чате — тоже сообщение.",
        "Я не слежу. Я просто жду.",
        "Батарея просила передать, что всё нормально.",
        "Ctrl+Z для жизни всё ещё в бете.",
        "Никто не пишет? Напиши первым."
    )
    private val english = arrayOf(
        "Waiting for messages, so you do not have to.",
        "99 bugs in the code. Fixed one. 127 bugs in the code.",
        "It works, so nobody touches it.",
        "Sleeping with one eye open.",
        "Your gif could be here.",
        "The cat walked on the keyboard and got promoted.",
        "Silence in a chat is a message too.",
        "The battery says it is fine.",
        "Undo for real life is still in beta.",
        "Nobody writes? Write first."
    )

    @JvmStatic
    fun random(): String {
        val language = LocaleController.getInstance().currentLocale?.language
        return (if (language == "ru") russian else english).random()
    }
}
