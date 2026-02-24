class ServiceDog : Dog(name = "") {
    var breed = "неизвестно"
    var height = 0.0
    var color = "неизвестно"
    var weight = 0.0
    var temper = "неизвестно"
    var serviceType = "неизвестно"
    var experience = 0

    override fun printInfo() {
        println("СЛУЖЕБНАЯ СОБАКА: $name")
        println("Порода: $breed")
        println("Рост: $height см")
        println("Окрас: $color")
        println("Вес: $weight кг")
        println("Характер: $temper")
        println("Тип службы $serviceType")
        println("Стаж: $experience")
        println("---")
    }

     override fun bark() {
        println("$name: Гав! Служу")
    }
    fun excuteCommand(cmd: String){
        println("$name выполняет: $cmd")
    }

    fun isReady(): Boolean{
        return experience >=2
    }
}