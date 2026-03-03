fun countVowels(text: String): Int {
    var count = 0
    val vowels = "aeiouAEIOU"

    for (char in text) {
        if (char in vowels) {
            count++
        }
    }
    return count
}