package transport

class Teleport(name: String, speed: Int, capacity: Int) : Transport(name, speed, capacity) {

    override fun move() {
        println("$name мгновенно перемещается в другое место.")
    }

    override fun specialAbility() {
        println("$name требует ману для активации и позволяет мгновенно перемещаться!")
    }
}
