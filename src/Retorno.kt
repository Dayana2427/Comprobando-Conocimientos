fun main () {
    print("Ingrese el valor de la base: ")
    val base = readln().toDouble()
    print("Ingrese el valor de la altura: ")
    val altura = readln().toDouble()
    val area = base * altura / 2
    println("El area del triangulo es: $area")
}