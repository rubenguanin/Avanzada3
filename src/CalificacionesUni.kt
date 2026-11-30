//4
//a
fun calificacionesAprobadas(notas: List<Double>): List<Double> = notas.filter { it >= 7 }
//b
fun calificacionesProm(notas: List<Double>): Double = notas.average()
//c
fun calificaionesRepor(notas: List<Double>): Int = notas.count { it < 7 }
//d
fun calificaionesTodosAprob(notas: List<Double>): Boolean = notas.all { it >= 7 }
//e
fun calificacionesObtenerAlta(notas: List<Double>): String =
    "Calificacion mas alta: ${notas.max()} y Calificacion mas baja: ${notas.min()}"

fun main() {
    val notas = listOf(
        8.5, 4.0, 9.2, 6.5, 7.0, 5.5, 10.0, 3.5, 8.0
    )
    val notasA = calificacionesAprobadas(notas)
    println("Literal a): $notasA")
    val notasB = calificacionesProm(notasA)
    println("Literal b): $notasB")
    val notasC = calificaionesRepor(notas)
    println("Literal c): $notasC")
    val notasD = calificaionesTodosAprob(notas)
    println("Literal d): $notasD")
    val notasEuno = calificacionesObtenerAlta(notas)
    println("Literal e): $notasEuno")


}