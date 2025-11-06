fun main() {
    print("Ingrese un número entre 1 a 7: ")
    val index = readln().toInt()

   val diaSemana = when(index){
       1 -> "Lunes"
       2 -> "Martes"
       3 -> "Miercoles"
       4 -> "Jueves"
       5 -> "Viernes"
       6 -> "Sabado"
       7 -> "Domingo"
       else -> {
           "Número incorrecto"
       }
   }
    if (index in 1..7)
    println("El indice $index pertenece al día: $diaSemana")
}