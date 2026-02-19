package first

import first.classes.Field

fun main() {
    val fields = arrayListOf<Field>()

    fun result() {
        fields.forEachIndexed { index, field ->
            println("Field #${index + 1}")
            field.printField()
            println()
        }
    }

    //TODO Очистка строк от крайних пробелов
    var (n, m) = readln().split(" ").map { it.toInt() }

    if (n == 0 && m == 0) result()
    else {
        while (!(n == 0 && m == 0)) {
            val tmp = Field(n, m)

            for (i in 1..n) tmp.addMines(readln())

            fields.add(tmp)

            readln().split(" ").map { it.toInt() }.let {
                n = it[0]
                m = it[1]
            }
        }

        result()
    }
}

