//Funcions genericas
//clase generica

class Caja<T>(val contenido: T) {
    //Generalmente calse generica debe teenr un constructor

    fun obtener(): T {
        return contenido
    }
}

fun <T> describir(caja: Caja<T>): String {
    return "Contenido: ${caja.obtener()}"
}


fun main() {
    val cajaEnteros = Caja(25)
    val cajaString = Caja("Pedro")
    val cajaBoolean = Caja(true)
    println(describir(cajaEnteros))
    println(describir(cajaBoolean))
    println(describir(cajaString))


}