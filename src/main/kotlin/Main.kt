package parking

import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    while (true){
        val action = scanner.next()

        when (action){
            "exit" -> break

            "create" -> {
                val size = scanner.nextInt()
                ParkingLot.create(size)
            }

            "park" -> {
                val carNumber = scanner.next()
                val color = scanner.next()
                ParkingLot.parkCar(carNumber, color)
            }

            "leave" -> {
                val spot = scanner.nextInt()
                ParkingLot.leave(spot)
            }

            "status" -> ParkingLot.status()
        }


    }
}

object ParkingLot{
    var lotSize = 0

    val lotArea = mutableListOf<Car>()

    fun create(size : Int){
        if (size > 0) {
            lotSize = size
            lotArea.clear()
            repeat(lotSize) {
                lotArea.add(Car())
            }
            println("Created a parking lot with $size spots.")
        }
    }


    fun parkCar(carNumber : String, color : String){
        if (lotSize == 0){
            println("Sorry, a parking lot has not been created.")
            return
        }
        for (i in 0..<lotSize) {
            if (lotArea[i].number == "") {
                lotArea[i] = Car(carNumber, color)
                println("$color car parked in spot ${i + 1}.")
                return
            }
        }

        println("Sorry, the parking lot is full.")
    }

    fun leave(spot : Int){
        if (lotSize == 0){
            println("Sorry, a parking lot has not been created.")
            return
        }
        if (lotArea[spot - 1].number != "") {
            lotArea[spot - 1] = Car()
            println("Spot $spot is free.")
        } else{
            println("There is no car in spot $spot.")
        }
    }

    fun status(){
        if (lotSize == 0){
            println("Sorry, a parking lot has not been created.")
            return
        }
        if (lotArea.count { it.number != "" } == 0) {
            println("Parking lot is empty.")
            return
        }
        for (i in lotArea.sortedBy { it.number }.indices){
            if (lotArea[i].number != "" ){
                println("${i + 1} ${lotArea[i].number} ${lotArea[i].color}")
            }
        }
    }
}

data class Car(val number : String = "", val color : String = "")