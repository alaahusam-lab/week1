package org.example
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //Even Or Odd
    var number = 7
    var result = if (number %2 == 0) "even"
    else "odd"
    println("The number $number is $result")

    //String Reverser
    val world = "Kotlin"
    val reversed = world.reversed()
    println("The reversed of $world is $reversed")

    //The Classic FizzBuzz
    for (i in 1..100){
        when {
            i % 15 == 0 -> print("FizzBuzz, ")
            i % 3 == 0 -> print("Fizz, ")
            i % 5 == 0 -> print("Buzz, ")
            else -> print("$i, ")
        }
    }

    //Sum of Numbers
    val n = 10
    var sum = 0
    for (i in 1..n){
        sum += 1
    }
    println("The sum of Numbers from $n is $sum")

    //Vowel Counter
    val input = "Hello World"
    val vowels = listOf('a', 'e', 'i', 'o', 'u')
    var count = 0
    for (char in input.lowercase()){
        if (char in vowels){
            count++
        }

    }
    println("Thers are $count vowels in the string.")




 }
