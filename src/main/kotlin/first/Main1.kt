package first

import first.classes.Field

fun main() {
    val fld = Field(4, 4)

    fld.addMines("**..")
    fld.addMines("..*.")
    fld.addMines(".*..")
    fld.addMines("...*")

//    fld.printField()
}

