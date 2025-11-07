/*
class FillInTheBlankQuestion(
    val questionText: String,
    val answer: String,
    val difficulty: String
)

class TrueOrFalseQuestion(
    val questionText: String,
    val answer: Boolean,
    val difficulty: String
)

class NumericQuestion(
    val questionText: String,
    val answer: Int,
    val difficulty: String
)
*/

//Replacing all 3 above with a single generic type
data class Question<T>(
    val questionText: String,
    val answer: T,
    val difficulty: Difficulty
)

enum class Difficulty {
    EASY, MEDIUM, HARD
}

class Quiz {
    val question1 = Question<String>(
        "Quoth the raven ___",
        "nevermore",
        Difficulty.MEDIUM
    )
    val question2 = Question<Boolean>(
        "The sky is green. True or false",
        false,
        Difficulty.EASY
    )
    val question3 = Question<Int>(
        "How many days are there between full moons?",
        28,
        Difficulty.HARD
    )

    companion object StudentProgress {
        var total: Int = 10
        var answered: Int = 3
    }
}

/** Extension Property **/
/** Extension properties can't store data, so they must be get-only. **/
val Quiz.StudentProgress.progressText: String
    get() = "${answered} of ${total} answered"

/** Extension Functions **/
/** Extension functions automatically take the scope of the extended class/data type **/
fun Quiz.StudentProgress.printProgressBar() {
    repeat(answered)  { print("▓") }
    repeat(this.total - Quiz.answered) { println("▒") }
}


fun useGenericsInMain() {
    Quiz.printProgressBar()
//    println("${Quiz.answered} of ${Quiz.total} answered.")
    println(Quiz.progressText)
}