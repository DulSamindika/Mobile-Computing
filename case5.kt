fun removeDuplicates(numbers: List<Int>): List<Int> {
    val newList = mutableListOf<Int>()

    for (num in numbers) {
        if (!newList.contains(num)) {
            newList.add(num)
        }
    }
    return newList
}