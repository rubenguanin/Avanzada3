//Identificar la operacion que quetremos realizar
// Identificar que tipo de datos podriamos utilizar

fun <T> mostrarDatos(dato1: T) { //Funcion no pura
    println(dato1)
}

fun <T> identidad(valor: T): T {
    return valor
}

fun <T> obtenerPrimerElemento(lista: List<T>): T? { //T? = voy a deovlver u obtener un resultado generico o puede ser nulo
    return lista.firstOrNull()
}

fun <T> intercambiarValores(lista: MutableList<T>, pos1: Int, pos2: Int) {  //No es funcion pura
    val temp = lista[pos1]
    lista[pos1] = lista[pos2]
    lista[pos2] = temp
}

fun <T> comparar(v1: T, v2: T): Boolean = v1 == v2

//Restriccion generica <Tipo :Tipo>  > o <
//Es mejor usar el >Comparable -> compareTO

fun <T : Comparable<T>> obtenerMayor(a: T, b: T): T { //Generica
    return if (a.compareTo(b) > 0) a else b
}

fun <T : Number> mostrarNumero(numero: T) {   //por tipo de dato especifico(NUm)
    println(numero)
}


fun main() {
    mostrarDatos(25)
    mostrarDatos("Hola")
    mostrarDatos(2.5)
    mostrarDatos(true)


    val numero = identidad(10)
    println(numero)
    val texto = identidad("Chao")
    println(texto)

    val numeros = obtenerPrimerElemento(listOf(1, 2, 3))
    println(numeros)
    val vocales = obtenerPrimerElemento(listOf("a", "e", "i"))
    println(vocales)
    val lis = obtenerPrimerElemento(listOf(null, 1, 2, 3))
    println(lis)


}