package com.newcode316.zerotokotlin.Fundamentos_Kotlin

import java.math.BigDecimal
import java.util.Locale

/**
 * Proyecto: Zero to Kotlin
 * Creado por: topca
 */

/** Un bit es la unidad más básica del sistema de informático. Que sirve para guardar información.
 * 1 Kb = 1024 bits = 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024.
 * 1 MB = 1024 Kb.
 * 1 Gb = 1024 MB.
 * 1 Tb = 1024 Gb.
 */
fun main(){
    println("************ Tipos de Datos ************\n")
    println("--------- Textos ---------\n")
    println("_____ Variables con Char _____")
    val inicial: Char = 'M'
    val numero: Char = '7' // es el carácter 7, no la cantidad 7
    val simbolo: Char = '$'
    print(inicial)
    print(numero)
    print(simbolo + "\n")

    println("_____ Variables con String _____")
    val iniciales: String = "M7$"
    println(iniciales+"\n")

    println("--------- Variables con Boolean ---------")
    // Primera forma para asignar valor a un Boolean
    val soyInstructor = "si" // true = 1
    println("Soy instructor: $soyInstructor")

    // segunda forma para asignar valor a un Boolean
    val soyChino: Boolean = false
    println("Soy de China: $soyChino")

    // Tercera forma de asignar valor a un Boolean
    val conectado: Boolean
    conectado = true
    println("¿Esta conectado? : $conectado")

    println("")
    println("************ Rangos de Números ************\n")

    println("--------- Enteros ---------\n")

    println("_____ Variables con Byte _____") // El Rango de "Byte" va desde -128 hasta 127
    val trabajos: Byte = 3 // Declaración de variable "trabajos"
    println("Trabajos: $trabajos") // Imprimimos por pantalla
    val minByte = Byte.MIN_VALUE // consulta de valor Mínimo de "Byte".
    val maxByte = Byte.MAX_VALUE // Consulta de valor Maximo de "Byte".
    println("El rango de Byte va desde $minByte hasta $maxByte \n" ) // Imprimimos por pantallas los valores Mínimos y Máximos.

    println("_____ Variables con Short _____") // el rango de "Short" va desde -32768 hasta 32767
    val diasTrabajados: Short = 500 // Declaración de variable "diasTrabajados"
    println("Dias trabajados: $diasTrabajados") // Imprimimos por pantalla
    val minShort = Short.MIN_VALUE // consulta de valor Mínimo de "Short".
    val maxShort = Short.MAX_VALUE // Consulta de valor Maximo de "Short".
    println("El rango de Short va desde $minShort hasta $maxShort \n") // Imprimimos por pantallas los valores Mínimos y Máximos.


    println("_____ Variables con Int _____") // El rango de "Int" va desde -2147483648 hasta 2147483647
    val minutosTrabajados: Int = 300_430 // Declaración de variable "minutosTrabajados"
    println("Minutos Trabajados: $minutosTrabajados") // Imprimimos por pantalla
    val minInt = Int.MIN_VALUE // consulta de valor Mínimo de "Int"
    val maxInt = Int.MAX_VALUE // consulta de valor Maximo de "Int"
    println("El rango de Int va desde $minInt hasta $maxInt \n")


    println("_____ Variables con Long _____") // El rango de "Long" va desde -9223372036854775807L hasta 9223372036854775807L
    val segundoTrabajados: Long = 200_000_000_000L // Declaración de variable "segundoTrabajados"
    println("Segundo Trabajados: $segundoTrabajados") // Imprimimos por pantalla
    val minLong = Long.MIN_VALUE // consulta de valor Mínimo de "Long"
    val maxLong = Long.MAX_VALUE // consulta de valor Maximo de "Long"
    println("El rango de Long va desde $minLong hasta $maxLong")

    println("")

    // Formas para asignar valor a números Decimales.
    println("--------- Decimales ---------")

    println("_____ Variables con Float _____") // El Rango de "Float" va desde 1.4E-45F hasta 3.4028235E38F
    val estatura: Float = 1.48f // Declaración de variable "estatura"
    println("Estatura: $estatura m") // Imprimimos por pantalla
    val minFloat = Float.MIN_VALUE // consulta de valor Mínimo de "Float"
    val maxFloat = Float.MAX_VALUE // // consulta de valor Maximo de "Float"
    println("El rango de Flat va desde $minFloat hasta $maxFloat \n")


    println("_____ Variables con Double _____") // El Rango de "Double" va desde 4.9E-324 hasta 1.7976931348623157E308
    val pi: Double = 3.141_592_653_589_793 // Declaración de variable "pi"
    println("Número PI: $pi") // Imprimimos por pantalla
    val minDouble = Double.MIN_VALUE // consulta de valor Mínimo de Double
    val maxDouble = Double.MAX_VALUE // consulta de valor Maximo de Double
    println("El rango de Double va desde $minDouble hasta $maxDouble \n")


    println("_____ Variables con BigDecimal _____") // No tiene rango fijo: crece según las cifras del número.
    val piExacto: BigDecimal = BigDecimal("3.141592653589793238462643383279") // Declaración de variable "piExacto"
    println("Número PI: $piExacto") // Imprimimos por pantalla
    val cifrasTotales = piExacto.precision() // Consulta cuántas cifras tiene en total
    val cifrasDecimales = piExacto.scale() // Consulta cuántas cifras tiene después del punto
    println("Tiene $cifrasTotales cifras en total y $cifrasDecimales decimales \n")



    println("************ Tabla de Tipos de Datos ************\n")

    // PASO 1: crear los moldes de las filas. Cada % es una casilla de la tabla.
    // Molde para textos y decimales (títulos, Boolean, Float y Double).
    // %-8s -> texto en 8 espacios, pegado a la izquierda (por el signo -).
    // %4s  -> texto en 4 espacios, pegado a la derecha.
    val filaTexto = "| %-8s | %4s | %26s | %25s | %9s | %9s | %14s |"

    /** Nota Explicativa.
    %  -  8  s
    │  │  │  └── qué dato va: s = texto, d = número entero
    │  │  └───── ancho: cuántos espacios ocupa
    │  └──────── pegado a la izquierda (sin él -, va a la derecha)
    └─────────── aquí empieza una casilla
    */

    // Molde para números enteros (Byte, Short, Int y Long).
    // %4d   -> número entero en 4 espacios, pegado a la derecha.
    // %,26d -> número entero en 26 espacios, con coma de miles.
    val filaEntero = "| %-8s | %4d | %,26d | %,25d | %9s | %9s | %14s |"

    // Línea divisoria: repite el guion 117 veces, que es el ancho de la tabla.
    val linea = "-".repeat(117)

    // PASO 2: imprimir los títulos.
    println(linea)
    println(filaTexto.format("Tipo", "Bits", "Desde", "Hasta", "Decimales", "Exponente", "Significativos"))
    println(linea)

    // PASO 3: imprimir cada tipo. Los datos van en el mismo orden de los títulos.
    // SIZE_BITS consulta cuántos bits ocupa el tipo. Las comillas con los signos de "" dejan la casilla en blanco.
    println(filaTexto.format("Boolean", "1", "0", "1", "", "", ""))
    println(filaEntero.format(Locale.US, "Byte", Byte.SIZE_BITS, minByte, maxByte, "", "", ""))
    println(filaEntero.format(Locale.US, "Short", Short.SIZE_BITS, minShort, maxShort, "", "", ""))
    println(filaEntero.format(Locale.US, "Int", Int.SIZE_BITS, minInt, maxInt, "", "", ""))
    println(filaEntero.format(Locale.US, "Long", Long.SIZE_BITS, minLong, maxLong, "", "", ""))
    println(filaTexto.format("Float", Float.SIZE_BITS, minFloat, maxFloat, "6 a 7", "8", "24"))
    println(filaTexto.format("Double", Double.SIZE_BITS, minDouble, maxDouble, "15 a 16", "11", "53"))
    println(linea)



}