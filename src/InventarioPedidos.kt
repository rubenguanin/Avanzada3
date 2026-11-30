//8
data class Productos(val codigo: Int, val nombre: String, val categoria: String, val stock: Int, val precio: Double)
//a
fun productosStockInferior(producto: List<Productos>): List<Productos> = producto.filter { it.stock < 10 }
//b
fun productosReposicion(producto: List<Productos>): List<String> = producto.map { it.nombre }

//c
fun productosCategoria(producto: List<Productos>) = producto.groupBy { it.categoria }
//d
fun productosCalcular(producto: List<Productos>) = producto.groupBy { it.categoria }
    .mapValues { (_, lista) -> lista.sumOf { it.stock * it.precio } }
//e
fun productosMayor(productos: List<Productos>): Productos =
    productos.maxBy { it.stock * it.precio }
//f
fun productosCero(productos: List<Productos>): Boolean = productos.all { it.stock > 0 }
//g
fun productosOrenar(productos: List<Productos>): List<Productos> =
    productos.sortedByDescending { it.stock * it.precio }


fun main() {
    val inventario = listOf(
        Productos(101, "Laptop Dell", "Tecnología", 4, 900.0),
        Productos(102, "Mouse Óptico", "Tecnología", 25, 15.0),
        Productos(103, "Teclado Mecánico", "Tecnología", 8, 70.0),
        Productos(104, "Monitor 24\"", "Tecnología", 6, 220.0),
        Productos(105, "Silla Ergonómica", "Muebles", 3, 180.0),
        Productos(106, "Escritorio L", "Muebles", 12, 250.0),
        Productos(107, "Estantería", "Muebles", 5, 110.0),
        Productos(108, "Cafetera", "Hogar", 15, 65.0),
        Productos(109, "Lámpara LED", "Hogar", 2, 30.0),
        Productos(110, "Ventilador", "Hogar", 11, 45.0)
    )
    val productosA = productosStockInferior(inventario)
    println("Literal a): $productosA")
    val productosB = productosReposicion(productosA)
    println("Literal b): $productosB")
    val productosC = productosCategoria(inventario)
    println("Literal c): $productosC")
    val productosD = productosCalcular(inventario)
    println("Literal d): $productosD")
    val productosE = productosMayor(inventario)
    println("Literal e): $productosE")
    val productosF = productosCero(inventario)
    println("Literal f): $productosF")
    val productosG = productosOrenar(inventario)
    println("Literal g): $productosG")


}