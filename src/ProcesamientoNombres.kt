//2
fun nombresConA(nombre: List<String>): List<String> = nombre.filter { it.startsWith("A") }
fun nombrestranformar(nombres: List<String>): List<String> = nombres.map { it.uppercase() }
fun nombresOrdenar(nombre: List<String>): List<String> = nombre.sorted()
fun nombresCnatidad(nombre: List<String>): Int = nombre.count { it.length > 5 }
//fun procesamientoNombres(nombre: List<String>): List<String> =
//nombre.filter { it.startsWith("A") }.map { it.uppercase() }.sorted().count { it.length > 5 }

fun main() {
    val nombres = listOf(
        "Andres", "Maria", "Ana", "Alejandro", "Pedro", "Antonio", "Sofia"
    )
    val nombresA = nombresConA(nombres)
    println("Literal a) : $nombresA")
    val nombresB = nombrestranformar(nombres)
    println("Literal b) : $nombresB")
    val nombresC = nombresOrdenar(nombres)
    println("Literal c) : $nombresC")
    val nombresD = nombresCnatidad(nombres)
    println("Literal d) : $nombresD")
    //val p = procesamientoNombres(nombres)
    //println(p)


}