package com.newcode316.zerotokotlin.Fundamentos_Kotlin

import java.util.Locale

/**
 * Proyecto: Zero to Kotlin
 * Creado por: topca
 */


// entrada de datos y Concatenación.

fun main (){

     println ("Entrada de Datos, readln() ")

    // PASO 1: pedir la cota del BM.
    print("Ingrese Cota del BM: ") // Muestra el mensaje sin bajar de línea.
    val textoBm: String = readln() // Espera a que el usuario escriba y pulse Enter. Lo guarda como texto.
    val cotaBm: Double = textoBm.toDouble() // Convierte el texto a número decimal para poder calcular.

    // PASO 2: pedir la vista más, que es la lectura de la mira sobre el BM.
    print("Ingrese Vista (+): ") // Muestra el mensaje sin bajar de línea.
    val textoVistaMas: String = readln() // Espera a que el usuario escriba y pulse Enter. Lo guarda como texto.
    val vistaMas: Double = textoVistaMas.toDouble() // Convierte el texto a número decimal para poder calcular.

    // PASO 3: calcular la altura instrumental.
    val alturaInstrumental: Double = cotaBm + vistaMas // Fórmula: altura instrumental = cota del BM + vista más

    println("Altura instrumental: %.3f m".format(Locale.US, alturaInstrumental)) // Imprime el resultado. %.3f lo muestra con 3 decimales y Locale.US usa punto decimal.

    // PASO 4: pedir la vista menos, que es la lectura de la mira sobre el punto nuevo.
    print("Ingrese Vista (-): ") // Muestra el mensaje sin bajar de línea.
    val textVistaMenos: String = readln() // Espera a que el usuario escriba y pulse Enter. Lo guarda como texto.
    val vistaMenos: Double = textVistaMenos.toDouble() // Convierte el texto a número decimal para poder calcular.

    // PASO 5: calcular la cota del punto.
    val cotaPunto: Double = alturaInstrumental - vistaMenos // Fórmula: Cota del punto = altura instrumental - vista menos
    println("Cota Punto: %.3f m".format(Locale.US, cotaPunto)) // Imprime el resultado. %.3f lo muestra con 3 decimales y Locale.US usa punto decimal.

    println("Multiline String ") // Raw String
    val multiLineasMultiples: String = """
        Hola, estoy "escribiendo"
            con sangrías!
    """ // Multiline String permite cadenas de textos con formatos y estilos más completos.
    println(multiLineasMultiples)


}