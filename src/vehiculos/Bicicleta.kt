package vehiculos

class Bicicleta(marca: String, modelo: String, anio: Int) :
    Vehiculo(marca, modelo, anio), AccionVehiculo, Transporte {

    override val medio: String = "terrestre"

    override fun info() {
        println("Bicicleta: $marca $modelo ($anio) - Medio: $medio")
    }

    override fun moverse() {
        println("La bicicleta se mueve al pedalear.")
    }
}
