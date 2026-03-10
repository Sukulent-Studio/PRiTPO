package second

//fun block(): MutableList<String> {
//    val contestans = mutableMapOf<String, List<String>>()
//    val line = readln().split(" ")
//    if (contestans[line[0]].isNullOrEmpty())
//}
//
//fun main() {
//    val tables = mutableListOf<MutableList<String>>()
//    val n = readln().toInt()
//
//    for (i in 0..<n) {
//        readln()
//        tables.add(block())
//    }
//}

typealias Tab = MutableMap<String, MutableMap<String, MutableList<Pair<String, String>>>>

fun main() {
    println("Please enter number:")
    val tabs: MutableList<Tab> = mutableListOf()
    val times = readln().toInt()
    var count = -1

    while (true) {
        val input = readln()
        if (input.isEmpty()) {
            count++
            if (count == times) break
            continue
        }

        val data = input.split(" ")
        if (data.size != 4) continue
        try {
            tabs[count].getOrPut(data[0]) {mutableMapOf(Pair(data[1], mutableListOf()))}
                .getOrPut(data[1]) { mutableListOf() }
                .add(Pair(data[2], data[3]))
        }
        catch (e: IndexOutOfBoundsException) {
            tabs.add(mutableMapOf(Pair(data[0], mutableMapOf(Pair(data[1], mutableListOf(Pair(data[2], data[3])))))))
        }

    }

    println(tabs)

}