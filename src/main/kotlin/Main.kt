package parking

import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    while (true){
        val action = scanner.next()

        when (action){
            "exit" -> break

            "park" -> {
                val carNumber = scanner.next()
                val color = scanner.next()
                ParkingLot.parkCar(carNumber, color)
            }

            "leave" -> {
                val spot = scanner.nextInt()
                ParkingLot.leave(spot)
            }
        }


    }
}

object ParkingLot{
    val lotArea = MutableList(20){ Car() }

    fun parkCar(carNumber : String, color : String){
        for (i in 0..19) {
            if (lotArea[i].number == "") {
                lotArea[i] = Car(carNumber, color)
                println("$color car parked in spot ${i + 1}.")
                return
            }
        }

        println("Sorry, the parking lot is full.")
    }

    fun leave(spot : Int){
        if (lotArea[spot - 1].number != "") {
            lotArea[spot - 1] = Car()
            println("Spot $spot is free.")
        } else{
            println("There is no car in spot $spot.")
        }
    }
}

data class Car(val number : String = "", val color : String = "")