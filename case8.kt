fun sumOfPositiveNumbers(numbers: List<Int>): Int {
    var sum = 0
    for (num in numbers) {
        if (num > 0) {
            sum += num
        }
    }
    return sum
}