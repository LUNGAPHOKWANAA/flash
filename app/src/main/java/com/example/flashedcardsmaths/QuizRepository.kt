package com.example.flashedcardsmaths

object QuizRepository {
    val questions: MutableList<Question> = mutableListOf()
    var correctCount: Int = 0

    init {
        loadMathQuestions()
    }

    private fun loadMathQuestions() {
        questions.clear()
        //Basic arithmetic
        questions.add(Question("5 + 7 = 12.", true))
        questions.add(Question("9 - 4 = 6.",false))
        questions.add(Question("6 x 7 =42.", true))
        questions.add(Question("81 divide by 9 = 8.", false))

        //Number properties
        questions.add(Question("0 is an even number.", true))
        questions.add(Question("1 is a prime number.", false))
        questions.add(Question("A prime number has exactly two distinct positive divisors.",true))

        // Fractions & decimals
        questions.add(Question("1/2 + 1/3 = 5/6.", true))
        questions.add(Question("0.25 is equal to 1/3.", false))

        //Powers & roots
        questions.add(Question("The square root of 49 is 7.", true))
        questions.add(Question("2^5 = 32.", true))
        questions.add(Question("3^3 = 26.", false))

        // Geometry & measurement

        questions.add(Question("A triangle's interior angles sum to 180 degrees.", true))
        questions.add(Question("All rectangles are squares.", false))

        // Algebra basics

        questions.add(Question("if x = 3 and y = 2, then x + y = 6.", false))
        questions.add(Question("The equation 2x = 8 has solution x = 4.", true))

        // Word/problem reasoning
        questions.add(Question("If you add three consecutive integers, the result is divisable by 3.", true))
        questions.add(Question("There are infinitely many prime numbers.", true))

        // Slightly trickier
        questions.add(Question("The number 0.999... (repeating) equal.", true))
        questions.add(Question("A circle has more than one centre.", false))
    }

    fun reset() {
        correctCount = 0
        if (questions.isEmpty()) loadMathQuestions()
    }

    fun shuffleQuestions() {
        questions.shuffle()
    }
}