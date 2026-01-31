import java.lang.reflect.Array.set

fun main() {
    val numbers = listOf(1, 2, 3, 2, 4, 3)
    val mutableCopy = numbers.toSet().toMutableList()
    mutableCopy.add(10)
    println(mutableCopy)

    val words = listOf(
        "apple", "banana", "apple",
        "orange", "banana", "apple"
    )
    val mutableMap = mutableMapOf<String, Int>()
    for (word in words) {
        mutableMap[word] = mutableMap.getOrDefault(word, 0) + 1
    }
    val wordCountMap: Map<String, Int> = mutableMap
    println("Частота слов: $wordCountMap")

}