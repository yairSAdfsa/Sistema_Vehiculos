package vehiculos

class Auto(marca: String, modelo: String, anio: Int) :
    Vehiculo(marca, modelo, anio), AccionVehiculo, Transporte {

    override val medio: String = "terrestre"

    override fun info() {
        println("Auto: $marca $modelo ($anio) - Medio: $medio")
    }

    override fun moverse() {
        println("El auto se mueve usando gasolina o electricidad.")
    }
}
