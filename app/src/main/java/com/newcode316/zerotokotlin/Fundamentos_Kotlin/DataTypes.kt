package com.newcode316.zerotokotlin.Fundamentos_Kotlin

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
    println("---------------------------------- ")
    println("************ Boolean ************")
    // Primera forma para asignar valor a un Boolean
    val soyInstructor = "si" // true = 1
    println("Soy instructor: " + soyInstructor)

    // segunda forma para asignar valor a un Boolean
    val soyChino: Boolean = false
    println("Soy de China: " + soyChino)

    // Tercera forma de asignar valor a un Boolean
    val conectado: Boolean
    conectado = true
    println("¿Esta conectado? : " + conectado)

    println("")
    println("-------- Rangos de Numeros -------- ")

    // Formas para asignar valor a números enteros.
    println("************ Enteros ************")
    val trabajos: Byte = 3 // Entero con un solo numero
    println("Trabajos: " + trabajos)

    val diasTrabajados: Short = 500 // Entero con tres Números
    println("Dias trabajados: " + diasTrabajados)

    val minutosTrabajados: Int = 300_430 // Entero con seis Números
    println("Minutos Trabajados: " + minutosTrabajados)

    val segundoTrabajados: Long = 200_000_000_000L // Entero con doce Números
    println("Segundo Trabajados: " + segundoTrabajados)

    println("")

    // Formas para asignar valor a números Decimales.
    println("************ Decimales ************")

    val estatura: Float = 1.48f // Decimal con dos Números Decimales
    println("Estatura: " + estatura + " m")

    val pi: Double = 3.141_592_653_589_793
    println("Número PI: " + pi)

    println("")
    println("---------------------------------- ")

}