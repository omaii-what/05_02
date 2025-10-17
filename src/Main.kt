fun main() {
    println("Введите координаты точки: ")
    println("X1: "); val x1 = readln()
    println("Y1: "); val y1 = readln()
    println("X2: "); val x2 = readln()
    println("Y2: "); val y2 = readln()
    val Point = Point(x1.toDouble(), y1.toDouble(), x2.toDouble(), y2.toDouble() )
    println("Расстояние между точками = ${Point.length()}")
}