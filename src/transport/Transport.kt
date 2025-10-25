package transport
open class Transport(
    val name: String,
    val speed: Int,
    val capacity: Int
) {

    fun describe() {
        println("Транспорт: $name, скорость: $speed, вместимость: $capacity человек.")
    }
     fun move() {
        println("$name движется по миру...")
    }

    // Специальная способность (будет переопределяться)
     fun specialAbility() {
        println("$name имеет особую способность.")
    }
}
