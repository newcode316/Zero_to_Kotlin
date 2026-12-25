package com.newcode316.zerotokotlin.Fundamentos_Kotlin

/**
 * Una variable es un espacio en la memoria con un nombre donde se guarda un dato que el programa necesita recordar.
 * Se llama variable porque su contenido puede variar.
 * Declarar es crear la variable.
 * En Kotlin se hace con la palabra clave var, seguida del nombre, el signo = y el valor inicial:
 */

/**
 *Una constante es un dato con nombre que no cambia durante la ejecución del programa.
 * En Kotlin se declara con val (de value). La sintaxis es idéntica a var: val toleranciaCierre = 0.010.
 * La diferencia es que después no se puede reasignar: si escribes toleranciaCierre = 0.02.
 * El compilador marca error "Val cannot be reassigned".
 */

fun main (){
    var age = 33 // Declaración de Variable de lectura y escritura
    age = 35 // Se puede reasignar.
    val name = "Jesus" // Declaración de un Constante que es de solo lectura.
    // name = "CodeJ3:16 // no pude ser reasignada marca error.

    println( "nombre: "+ name +","+ " Edad: " + age) // imprime los datos y al final añade un salto de línea.
}