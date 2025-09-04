package vehiculos

fun main() {

    val auto = Auto("Toyota", "Corolla", 2022)
    val bici = Bicicleta("Trek", "Domane", 2021)


    auto.info()
    bici.info()


    auto.moverse()
    bici.moverse()
}
