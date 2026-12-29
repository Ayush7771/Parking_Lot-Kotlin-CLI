package parking

import java.util.Scanner

fun main() {
    val parkingLot = mutableListOf<Car>()
    val scanner = Scanner(System.`in`)
    parkingLot.add(Car("AAAAAAAA", "Black"))

    val action = scanner.next()

    when(action){
        "park" -> {
            val number = scanner.next()
            val color = scanner.next()
            parkingLot.add(Car(number, color))
            println("$color car parked in spot ${parkingLot.size}.")
        }
        "leave" ->{
            val spot = scanner.nextInt()
            if (parkingLot.size >= spot) {
                parkingLot.removeAt(spot - 1)
                println("Spot $spot is free.")
            } else{
                println("There is no car in spot $spot.")
            }
        }
    }
}

data class Car(val number : String, val color : String)