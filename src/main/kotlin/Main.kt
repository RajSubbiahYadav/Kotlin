//fun main() {
//    println("Please enter something")
//    val raj = readln()
//    val isInteger = raj.toIntOrNull()
//  //  val isEven = isInteger % 2 == 0
//    println("Is the Number Even $isInteger")
//    //val x = 12
//    //val y = 462
//    //val areBothEven = x % 2 == 0 || y % 2 == 0 && x + raj == 474
//    //println("Is x an even number? $areBothEven")
//}
//
//
//
//fun main(){
//    val x = 5
//    val y = 6
//    val areBothEven = x % 2 == 0 && y % 2 == 0
//    println("Is x an Even number ${areBothEven}")
//}
//
//

//
//
//fun main(){
//    println("Enter any Number")
//    val input = readln()
//    val num = input.toIntOrNull()
//
//    if(num != null) {
//    val isEven = num % 2 == 0
//        if(isEven){
//            println("The number is Even")
//        }else{
//            println("The number is odd!")
//        }
//    } else {
//    println("DUDE enter a Valid number")
//    }
//}
//
//
//fun main(){
//    println("Enter any Number")
//    val input = readln()
//    val num = input.toIntOrNull()
//
//    if(num != null) {
//        val output = if(num % 2 == 0){
//            "The number is Even!"
//        } else{
//            "The number is Odd!"
//        }
//        println(output)
//    } else {
//        println("DUDE enter a Valid number")
//    }
//}
//
//fun main(){
//    println("Enter any Number")
//    val input = readln()
//    throw Exception("Dude this is worng!!!")
//    val num = try {
//        input.toInt()
//    }catch (e: NumberFormatException) {
//        0
//    }
//
//    val output = when(num){
//        3 -> "The number is Three"
//        5 -> "The number is Five"
//        in 4 .. 20 -> "The number is between 6 to 20"
//        else -> "I have no idea"
//    }
//    println(output)
//}
//
// Arrays
//


//fun main(){
//    val input = readln()
//    val inputAsInteger = input.toIntOrNull()
//
//    val favNumbers = intArrayOf(1,2,5,649)
//
//    if(inputAsInteger != null && inputAsInteger < favNumbers.size) {
//        println("Your number is ${favNumbers[inputAsInteger]} ")
//    }
//    else{
//        println("Its an error!! please enter valid Index number")
//    }
//}

//fun main(){""
//    val x = 36
//    val y = 6
//    val areBothEven = x % 2 == 0 && y % 2 == 0
//    println("Is Both X & Y are Even? $areBothEven")
//}

//fun main(){
//    println("Please enter number:")
//    val number = readln()
//    val inputAsInteger = number.toIntOrNull() ?:0
//
//    val isEven = inputAsInteger % 2 == 0
//    println("Is the number even? $isEven")
//}

fun main() {

    val text: String? = null
    println(text!!.length)
}