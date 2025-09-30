package ru.netology.ru.netology

fun main() {

    val amount = 10_000
    val minCommission = 35
    val commissionPercentage = 0.75/100

    val commission = amount * commissionPercentage

    val result = if (commission < minCommission) minCommission else commission

    println("При переводе $amount рублей, комиссия составит: $result рублей")

}