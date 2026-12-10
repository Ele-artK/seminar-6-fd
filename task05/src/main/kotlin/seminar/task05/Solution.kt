package seminar.task05

data class Student(val name: String, val score: Int)

fun passingNames(students: Sequence<Student>, minScore: Int): Sequence<String> {

    return students.filter{it.score>=minScore}.map{it.name}
}

fun selectValues(
    source: Sequence<Int>,
    limit: Int,
    predicate: (Int) -> Boolean,
    transform: (Int) -> Int,
): List<Int> {
    if (limit < 0) {
        throw IllegalArgumentException("limit must be positive")
    }
    if(limit==0) return emptyList()

    return source.filter ( predicate ).take(limit).map(transform).toList()
}
