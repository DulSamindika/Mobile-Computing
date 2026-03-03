fun reverseList(words: List<String>): List<String> {
    val reversedList = mutableListOf<String>()

    for (i in words.size - 1 downTo 0) {
        reversedList.add(words[i])
    }
    return reversedList
}