package parking

import java.util.Scanner
import kotlin.properties.Delegates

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

            "reg_by_color" -> {
                val color = scanner.next()
                ParkingLot.carsByColor(color)
            }

            "spot_by_color" -> {
                val color = scanner.next()
                ParkingLot.spotByColor(color)
            }

            "spot_by_reg" -> {
                val number = scanner.next()
                ParkingLot.spotByNumber(number)
            }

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
                lotArea.add(Car(it + 1))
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
                lotArea[i] = Car(i + 1, carNumber, color)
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
            lotArea[spot - 1] = Car(spot)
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

    fun carsByColor(color : String){
        if (lotSize == 0){
            println("Sorry, a parking lot has not been created.")
            return
        }

        val list = mutableListOf<Car>()

        lotArea.forEach {
            if (it.color.equals(color, ignoreCase = true)) list.add(it)
        }

        if (list.isNotEmpty()){
            val sb = StringBuilder()
            for (i in list.sortedBy { it.number }.indices){
                if (i == list.lastIndex){
                    sb.append(list[i].number)
                }
                else sb.append("${list[i].number}, ")

            }
            println(sb)
        } else println("No cars with color $color were found.")
    }

    fun spotByColor(color : String){
        if (lotSize == 0){
            println("Sorry, a parking lot has not been created.")
            return
        }

        val list = mutableListOf<Car>()

        lotArea.forEach {
            if (it.color.equals(color, ignoreCase = true)) list.add(it)
        }

        if (list.isNotEmpty()){
            val sb = StringBuilder()

            for (i in list.sortedBy { it.spot }.indices){
                if (i == list.lastIndex){
                    sb.append(list[i].spot)
                }
                else sb.append("${list[i].spot}, ")
            }

            println(sb)
        } else println("No cars with color $color were found.")
    }

    fun spotByNumber(number: String){
        if (lotSize == 0){
            println("Sorry, a parking lot has not been created.")
            return
        }

        for (i in lotArea){
            if (i.number == number) {
                println(i.spot)
                return
            }
        }
        println("No cars with registration number $number were found.")

    }


}

data class Car(val spot : Int, val number : String = "", val color : String = "")