package vehiculos

open class Vehiculo(
    val marca: String,
    val modelo: String,
    val anio: Int
) {
    open fun info() {
        println("Vehículo: $marca $modelo ($anio)")
    }
}
