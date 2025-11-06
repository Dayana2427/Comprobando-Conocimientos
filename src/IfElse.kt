fun main() {
    println("Ingrese su nota: ")
    val nota = readln().toInt()

    if (nota == 10){
        println("Sobresaliente")
    } else if (nota in 7..9){
        println("Aprobado")
    } else if (nota in 5..6){
        println("Aprobado")
    }else if (nota < 5){
        println("Suspendido")
    }else{
        ""
    }
}