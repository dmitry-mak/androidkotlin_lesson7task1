package ru.netology.exceptions

class Donut(
    val isDonut: Boolean = true,
    val paidDuration: Int? = null,
    val placeholder: Any? = null,
    val canPublishFreeCopy: Boolean = true,
    val editMOde: String = "all" // "all", "duration"
) {

}
