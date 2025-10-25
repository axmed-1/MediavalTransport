import transport.*

fun main() {

    val transports: List<Transport> = listOf(
        Horse("конь", 60, 1),
        Dragon("дракон", 150, 2),
        Boat("лодка", 15, 2),
        Teleport("Телепорт", 1000, 5)
    )

    for (t in transports) {
        t.describe()
        t.move()
        t.specialAbility()
        println("")
    }
}
