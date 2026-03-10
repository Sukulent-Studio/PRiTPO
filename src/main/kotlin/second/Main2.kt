package second

typealias Tab = MutableMap<String, MutableMap<String, MutableList<Pair<Int, String>>>>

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
                .add(Pair(data[2].toInt(), data[3]))
        }
        catch (e: IndexOutOfBoundsException) {
            tabs.add(mutableMapOf(Pair(data[0],
                mutableMapOf(Pair(data[1], mutableListOf(Pair(data[2].toInt(), data[3]))))))
            )
        }

    }

    val res: MutableList<MutableList<Triple<String, Int, Int>>> = mutableListOf()
    tabs.forEach { table ->
        val localTable: MutableList<Triple<String, Int, Int>> = mutableListOf()
        for ((k1, v1) in table) { //Participant
            var closedTasks = 0
            var time = 0
            for ((k2, v2) in v1) { //Task
                if (v2.none { it.second == "C" }) continue
                for (tr in v2) {
                    if (tr.second == "I") time += 20
                    else if (tr.second == "C") {
                        time += tr.first
                        break
                    }
                }
                closedTasks++
            }
            if (closedTasks == 0) continue
            localTable.add(Triple(k1, closedTasks, time))
        }
        res.add(localTable)
    }

    res.forEach { table ->
        val sortedTable = table.sortedWith(
            compareBy<Triple<String, Int, Int>> { it.second }
                .thenByDescending { it.third }
                .thenBy { it.first }
        )

        sortedTable.forEach {
            println("${it.first} ${it.second} ${it.third}")
        }
        if (res.size > 1) println()
    }

//    tabs.forEach {
//        println("-----------------------------------------")
//        for ((k1, v1) in it) {
//            println(k1)
//            for ((k2, v2) in v1) {
//                println("   $k2")
//                v2.forEach { value ->
//                    println("   | $value")
//                }
//            }
//        }
//    }

}