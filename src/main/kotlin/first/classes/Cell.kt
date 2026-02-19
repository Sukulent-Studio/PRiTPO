package first.classes

import first.enums.Entities

class Cell {
    private var value = 0
    private var type = Entities.NUMBER

    constructor(type: Entities) {
        this.type = type
    }

    fun changeToMine(): Boolean {
        if (type == Entities.MINE) return false
        type = Entities.MINE
        return true
    }

    fun changeToNumber(): Boolean {
        if (type == Entities.NUMBER) return false
        type = Entities.NUMBER
        return true
    }

    fun getValue(): String {
        return when(type) {
            Entities.NUMBER -> value.toString()
            Entities.MINE -> "*"
        }
    }

    fun increaseValue(n: Int): Boolean {
        if (type == Entities.MINE) return false
        value += n
        return true
    }

}