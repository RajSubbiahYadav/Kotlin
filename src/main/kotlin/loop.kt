fun main(){
    println("Enter any Number")
    val input = readln()
    val num = input.toIntOrNull() ?.rem(3)
    val isEven = num!! % 2 == 0
    println("Is the given Number Even ${num}")
}