package io

import java.util.*
import jaskell.expression.Env
import jaskell.expression.ExpressionException
import jaskell.expression.parser.Parser

fun main(args: Array<String>) {
    val reader = Scanner(System.`in`)
    val parser = Parser()
    val env = Env()
    val prompt = ">>> "
    println("Welcome kisp.")
    while (true) {
        try {
            print(prompt)
            val input = reader.nextLine()
            var exp = parser.parse(input)
            exp = exp.makeAst()
            try {
                val value = exp.eval(env)
                println("$value")
            } catch (ex: ExpressionException) {
                println("parse error")
            }
        } catch (ex: InputMismatchException) {
            println("error")
        }
    }
}
