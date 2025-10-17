import kotlin.math.pow
import kotlin.math.sqrt

class Point (x1: Double, y1: Double, x2: Double, y2: Double){
    val x1 = x1
    val y1 = y1
    val x2 = x2
    val y2 = y2
    fun length() = sqrt((x2 - x1).pow(2) + (y2 - y1).pow(2))
}