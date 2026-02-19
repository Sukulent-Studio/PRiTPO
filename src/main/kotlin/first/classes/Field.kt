package first.classes

import first.enums.Entities

class Field(
    val n: Int,
    val m: Int
) {
    private val _field = List(n) { List(m) { Cell(Entities.NUMBER) } }
    private var _yPosition = 0

    private fun findMines(line: String): ArrayList<Int> {
        val res = arrayListOf<Int>()

        line.forEachIndexed { index, ch ->
            if (ch == '*') res.add(index)
        }

        return res
    }

    private fun placeMine(xPosition: Int) {
        val steps = listOf(
            Pair(1, 0), //right
            Pair(0, 1), //down
            Pair(-1, 0), //left
            Pair(0, -1), //up
            Pair(1, -1),
            Pair(1, 1),
            Pair(-1, -1),
            Pair(-1, 1),
        )

        _field[_yPosition][xPosition].changeToMine()

        for (step in steps) {
            val probPos = Pair(xPosition + step.first, _yPosition + step.second)

            if (probPos.first >= m || probPos.second >= n || probPos.first < 0 || probPos.second < 0) continue
            if (_field[probPos.second][probPos.first].getValue() == "*") continue

            _field[probPos.second][probPos.first].increaseValue(1)
        }

//        println()
//        println("For line: $_yPosition")
//        printField()

    }

    fun addMines(line: String): Boolean {
        if (line.length != m) return false
        if (_yPosition >= n) return false

        val positions = findMines(line)
        if (!positions.isEmpty()) {
            positions.forEach { position ->
                placeMine(position)
            }
        }
        _yPosition += 1

        return true
    }

    fun printField() {
        _field.forEach { line ->
            line.forEach { char -> print(char.getValue() + " ") }
            println()
        }
    }
}