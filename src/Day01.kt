import println
import readInput

fun main() {
    fun part1(input: List<String>): Int {

        // start = 50
        var currentDial = 50
        var cnt = 0

        for (i in input) {

//            println("dial pointing to $currentDial")
//            println("rotate to $i")

            val num = i.substring(1).toInt()

            when (i.first()) {
                'L' -> {
                    currentDial = (currentDial - num) % 100
                    if (currentDial < 0) currentDial += 100
                }

                'R' -> currentDial = (currentDial + num) % 100
            }

            if (currentDial == 0) cnt++
//            println("pointing at $currentDial")
        }

        return cnt
    }

    fun part2(input: List<String>): Int {

        // start = 50
        var currentDial = 50
        var cnt = 0

        for (i in input) {

//            println("dial pointing to $currentDial")
//            println("rotate to $i")

            val num = i.substring(1).toInt()

            when (i.first()) {

                'L' -> {
                    if (currentDial == 0) {
                        cnt += num / 100

                        val remain = num % 100
                        currentDial = if (remain == 0) 0 else 100 - remain

                    } else {
                        if (num >= currentDial) {
                            cnt++

                            val remain = num - currentDial

                            cnt += remain / 100

                            val finalRemain = remain % 100
                            currentDial = if (finalRemain == 0) 0 else 100 - finalRemain

                        } else {
                            currentDial -= num
                        }
                    }
                }

                'R' -> {
                    val sum = currentDial + num

                    cnt += sum / 100

                    currentDial = sum % 100
                }
            }

//            println("pointing at $currentDial")
        }

        return cnt

    }

    val testInput = readInput("Day01_test")

    check(part1(testInput) == 3)

    val input = readInput("Day01")
    part1(input).println()

    check(part2(testInput) == 6)

    part2(input).println()
}
