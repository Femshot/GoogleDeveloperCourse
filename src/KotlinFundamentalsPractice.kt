fun printNotificationSummary(numberOfMessages: Int) {
    if (numberOfMessages < 100) {
        println("You have $numberOfMessages notifications.")
    } else {
        println("Your phone is blowing up! You have 99+ notifications")
    }
}

fun usePrintNotificationSummaryInMain(){
    val morningNotification = 51
    val eveningNotification = 135

    printNotificationSummary(morningNotification)
    printNotificationSummary(eveningNotification)
}

fun ticketPrice(age: Int, isMonday: Boolean): Int {
    return when (age) {
        in 0..12 -> 15
        in 13..60 -> if (isMonday) 25 else 30
        in 61..100 -> 20
        else -> -1
    }
}

fun useTicketPricesInMain(){
    val child = 5
    val adult = 28
    val senior = 87

    val isMonday = true

    println("The movie ticket price for a person aged $child is $${ticketPrice(child, isMonday)}.")
    println("The movie ticket price for a person aged $adult is $${ticketPrice(adult, isMonday)}.")
    println("The movie ticket price for a person aged $senior is $${ticketPrice(senior, isMonday)}.")
    println("$$adult $$ $")
}


/** Section on Temperature lambda functions **/
val celsiusToFahrenheitFormula = { celsius: Double ->
    (9.0 / 5.0 * celsius) + 32
}

val kelvinToCelsiusFormula = { kelvin: Double ->
    kelvin - 273.15
}

val fahrenheitToKelvin = { fahrenheit: Double ->
    (5.0/9.0 * (fahrenheit - 32) + 273.15)
}

fun printFinalTemperature(
    initialMeasurement: Double,
    initialUnit: String,
    finalUnit: String,
    conversionFormula: (Double) -> Double
) {
    val finalMeasurement = String.format("%.2f", conversionFormula(initialMeasurement)) // two decimal places
    println("$initialMeasurement degrees $initialUnit is $finalMeasurement degrees $finalUnit.")
}

fun usePrintFinalTemperatureInMain(){
    printFinalTemperature(
        initialMeasurement = 27.0,
        initialUnit = "Celsius",
        finalUnit = "Fahrenheit",
        conversionFormula = celsiusToFahrenheitFormula
    )

    printFinalTemperature(
        initialMeasurement = 350.0,
        initialUnit = "Kelvin",
        finalUnit = "Celsius",
        conversionFormula = kelvinToCelsiusFormula
    )

    printFinalTemperature(
        initialMeasurement = 10.0,
        initialUnit = "Fahrenheit",
        finalUnit = "kelvin",
        conversionFormula = fahrenheitToKelvin
    )
}

class Song(
    val title: String,
    val artist: String,
    val yearPublished: String,
    val playCount: Int
) {
    val popularity: String
        get() = if (playCount >= 1000) "Popular" else "Unpopular"

    fun songDescription() {
        println("$title, performed byy $artist, was released in $yearPublished")
    }
}


class Person(val name: String, val age: Int, val hobby: String?, val referrer: Person?) {
    fun showProfile() {
        val profile = buildString {
            append("Name: $name\nAge: $age\n")
            if (hobby != null) {
                append("Likes to $hobby. ")
            }
            if (referrer != null) {
                append("Has a referrer named ${referrer.name}")
                if (referrer.hobby != null) {
                    append(", who like to ${referrer.hobby}\n")
                }
            } else {
                append("Doesn't have a referrer\n")
            }
        }
        println(profile)
    }

}

fun usePersonInMain() {
    val amanda = Person("Amanda", 33, "play tennis", null)
    val atiqah = Person("Atiqah", 28, "climb", amanda)

    amanda.showProfile()
    atiqah.showProfile()
}

/** Section on Phone classes **/
open class Phone(var isScreenLightOn: Boolean = false){
    open fun switchOn() {
        isScreenLightOn = true
    }

    open fun switchOff() {
        isScreenLightOn = false
    }

    fun checkPhoneScreenLight() {
        val phoneScreenLight = if (isScreenLightOn) "on" else "off"
        println("The phone screen's light is $phoneScreenLight.")
    }
}

class FoldablePhone(val isFolded: Boolean): Phone() {
    override fun switchOn() {
        if (!isFolded) {
            isScreenLightOn = true
        }
    }
}

/** Section looking at class Bid **/
class Bid(val amount: Int, val bidder: String)

fun auctionPrice(bid: Bid?, minimumPrice: Int): Int {
    return if (bid != null) bid.amount else minimumPrice
}

fun useBidInMain() {
    val winningBid = Bid(5000, "Private Collector")

    println("Item A is sold at ${auctionPrice(winningBid, 2000)}.")
    println("Item B is sold at ${auctionPrice(null, 3000)}.")
}