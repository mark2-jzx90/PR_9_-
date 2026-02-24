fun main() {
    val dogs = Array(4) {
        if(it < 2) Puppy() else ServiceDog()
    }
    for (i in 0..3) {
        println("Введите данные для ${i+1}-й собаки")
        if(dogs[i] is Puppy){
            println("тип: Обычная собака")
        }
        else{
            println("тип: Служебная собака")
        }

        print("Введите кличку: ")
        dogs[i].name = readln()

        print("Введите породу: ")
       if(dogs[i] is Puppy){
           (dogs[i] as Puppy).breed = readln()
       }
        else{
           (dogs[i] as ServiceDog).breed = readln()
       }

        print("Введите рост (см): ")
       val h = readln().toDouble()
        if(dogs[i] is Puppy){
            (dogs[i] as Puppy).height = h
        }
        else{
            (dogs[i] as ServiceDog).height = h
        }
        print("Введите окрас: ")
        val c = readln()
        if(dogs[i] is Puppy){
            (dogs[i] as Puppy).color = c
        }
        else{
            (dogs[i] as ServiceDog).color = c
        }

        print("Введите вес (кг): ")
        val w = readln().toDouble()
        if(dogs[i] is Puppy){
            (dogs[i] as Puppy).weight = w
        }
        else{
            (dogs[i] as ServiceDog).weight = w
        }

        print("Введите характер: ")
        val t = readln()
        if(dogs[i] is Puppy){
            (dogs[i] as Puppy).temper = t
        }
        else{
            (dogs[i] as ServiceDog).temper = t
        }

        if(dogs[i] is ServiceDog){
            val sd = dogs[i] as ServiceDog
            print("Введите типо службы")
            sd.serviceType = readln()
            print("Введите стаж (лет)")
            sd.experience = readln().toInt()
        }
    }
    println("\nИНФОРМАЦИЯ О СОБАКАХ")
    for (i in 0..3) {
        println("\nСобака №${i+1}:")
        dogs[i].printInfo()
        dogs[i].bark()

        dogs[i].size()
    }
}