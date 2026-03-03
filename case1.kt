fun sumOfEvenNumbers(numbers: List<Int>): Int {
    var sum = 0
    for (num in numbers) {
        if (num % 2 == 0) {
            sum += num
        }
    }
    return sum
}