class Puppy : Dog(name = "") {
    var breed = "неизвестно"
    var height = 0.0
    var color = "неизвестно"
    var weight = 0.0
    var temper = "неизвестно"

    override fun printInfo() {
        println("Собака $name")
        println("Порода: $breed")
        println("Рост: $height см")
        println("Окрас: $color")
        println("Вес: $weight кг")
        println("Характер: $temper")
        println("---")
    }

    fun bark() {
        println("$name: Гав-гав!")
    }

    fun size() {
        when {
            height < 30 -> println("$name - маленькая собака")
            height < 55 -> println("$name - средняя собака")
            else -> println("$name - крупная собака")
        }
    }
}