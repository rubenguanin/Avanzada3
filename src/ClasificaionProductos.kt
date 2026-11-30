//6
data class Producto(val nombre: String, val categoria: String, val precio: Double)

//a
fun productoSuperior(producto: List<Producto>): List<Producto> = producto.filter { it.precio > 50 }
//b
fun productoNombres(producto: List<Producto>): List<String> = producto.map { it.nombre }
//c
fun productosOrdenar(producto: List<Producto>): List<Producto> = producto.sortedBy { it.precio }
//d
fun productosAgrupar(producto: List<Producto>) = producto.groupBy { it.categoria }
//e
fun productosTotal(producto: List<Producto>): Double = producto.sumOf { it.precio }

fun main() {
    val productos = listOf(
        Producto("Laptop", "Tecnología", 850.0),
        Producto("Mouse", "Tecnología", 15.0),
        Producto("Silla Ergonómica", "Muebles", 180.0),
        Producto("Escritorio", "Muebles", 250.0),
        Producto("Audífonos", "Tecnología", 45.0),
        Producto("Lámpara de Mesa", "Hogar", 30.0),
        Producto("Cafetera", "Hogar", 75.0),
        Producto("Teclado Mecánico", "Tecnología", 65.0)
    )
    val productoA = productoSuperior(productos)
    println("Literal a): $productoA")
    val productoB = productoNombres(productos)
    println("Literal b): $productoB")
    val productoC = productosOrdenar(productos)
    println("Literal c): $productoC")
    val productoD = productosAgrupar(productos)
    println("Literal d): $productoD")
    val productoE = productosTotal(productos)
    println("Literal e): $productoE")

}