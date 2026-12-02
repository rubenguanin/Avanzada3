//1
//class Contenedor<T>(val elementos: List<T>) {
//
//    fun calcularCantidad(): Int {  //no generica pq no ncesaria
//        return elementos.size
//    }
//
//    fun obtenerPrimero(): T? {      //Tadicinal que devuelva un generico
//        return elementos.firstOrNull()
//    }
//
//    fun obtenerUltimo(): T? {
//        return elementos.lastOrNull()
//    }
//
//    fun determinarVacio(): Boolean {
//        return elementos.isEmpty()
//    }
//}

//2
fun <T, R> transformar(valor: T, operacion: (T) -> R): R {
    return operacion(valor)
}
//crear clase generica Repositorio que permita almacenar y procesar una coleccion de eelemntos de cuaklquier tipo
//una vez que ya permita almacenar cualquier tipo se ecesita generar 4 funciones
//1.-todos los elementos almacenados en la coleccion
//2.- Una funcion que reciba una condicion y deculkeva eleemntos que cumplan esa condicion
//3.-Contar elementos que cumplen una condicoin en esa coleccion
//4.-Devuelva nueva instancia del repo con añadie el emento

class Repositorio<T>(val coleccion: List<T>) {
    fun elementos(): List<T> = coleccion
    fun filtrar(condicion: (T) -> Boolean): List<T> = coleccion.filter(condicion)
    fun contar (condicon: (T)->Boolean): Int = coleccion.count(condicon)
    fun agregar(elemento: T): Repositorio<T> = Repositorio(coleccion + elemento)

}


fun main() {
//    val numeros = Contenedor(listOf(1, 2, 3, 4))
//    val vocales = Contenedor(listOf("a", "e", "i"))

//entero a cadena
    val resultado1 = transformar(1) {
        it.toString()
    }
    println(resultado1)

//cadena a longitud
    val resultado2 = transformar("Avanzada3") { it.length }
    println(resultado2)

//Entero a Decimal
    val resultado3 = transformar(1) { it.toDouble() }
    println(resultado3)
//Convertir una cadena a una cadena de bienvenida
    val resultado4 = transformar("Estudiantes") { "Bienvendios $it" }
    println(resultado4)


    val repoNumeros = Repositorio(listOf(10, 25, 30, 45, 50))

    println(repoNumeros.elementos())
    println( repoNumeros.filtrar { it > 25 })
    println( repoNumeros.contar { it > 25 })

    val repoNumerosNuevo = repoNumeros.agregar(60)
    println(repoNumeros.elementos())
    println( repoNumerosNuevo.elementos())


}