import println
import readInput

fun main() {

    fun part1IsValidID(str: String): Boolean {
        if(str.length % 2 != 0)
            return true

        val prior = str.substring(0..str.length/2)
        val sub = str.substring(str.length/2..<str.length)

        println("prior: $prior, sub: $sub")

        return false
    }

    fun part1(input: List<String>): Int {

        val slicedInput = input[0].split(",")
        var result = 0

        for(id in slicedInput){

            val parsed = id.split("-")

            val start = parsed.first().toLong()
            val end = parsed.last().toLong()

            for(i in start..end){
                if(part1IsValidID(i.toString())){
                    //TODO!!!!!!
                }
            }

            if(prior == sub)
                result += prior.toInt()

        }

        return result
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

    // Or read a large test input from the `src/Day02_test.txt` file:
    val testInput = readInput("Day02_test")

    check(part1(testInput) == 1227775554)

    // Read the input from the `src/Day02.txt` file.
    val input = readInput("Day02")
    part1(input).println()

    check(part2(testInput) == 6)

    part2(input).println()
}
