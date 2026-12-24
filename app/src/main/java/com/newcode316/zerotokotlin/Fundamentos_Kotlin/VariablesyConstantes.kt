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
    var age = 33 // Declaración de una Variable con un valor igual a 33 años.
    val name = "Jesus" // Declaración de un Constante
    age = 35 // reasignación de valor igual a 35 años.
    println( "nombre: "+ name +","+ " Edad: " + age)
}