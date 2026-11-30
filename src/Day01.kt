import java.io.FileReader
import java.util.*

class Day01 {
    companion object {
        private val day = Day01::class.simpleName
        fun fin(sample: Boolean) = Scanner(FileReader(if (sample) "src/${day}_sample.txt" else "src/$day.txt"))
    }

    class Part1(sample: Boolean) {
        val fin = fin(sample)

        fun solve() {

        }
    }

    class Part2(sample: Boolean) {
        val fin = fin(sample)

        fun solve() {

        }
    }
}

fun main() {
    Day01.Part1(sample = true).solve()
    Day01.Part1(sample = false).solve()
    Day01.Part2(sample = true).solve()
    Day01.Part2(sample = false).solve()
}
