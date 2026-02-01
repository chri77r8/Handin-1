package com.example.lib

fun main() {
    //EXERCISE 1
    println("Please enter your age: ") //Prints "please enter your age"
    val myAge: Int? = readln().toIntOrNull()//myAge reads the input the user writes in the terminal and converts the given value to an integer - reads any other value than Int as a null
    exercise1(myAge) //myAge is used as the argument for the "age" parameter

    //EXERCISE 2
    val list: List<Int> = listOf(2, 30, 60) //List of numbers to be used in exercise 2
    exercise2(list) //list is used as the argument for the numbers parameter

    //EXERCISE 3
    calculateAverage(list) //List of numbers from exercise 2 is used as argument for the numbers parameter

    //EXERCISE 4
    val myCPRNumber: Long = 2010035557 //CPR number entered as an integer
    exercise4(myCPRNumber) //myCPRNumber is used as argument for uncheckedCPRNumber parameter

    //EXERCISE 5
    exercise5()

    //EXERCISE 6
    val myName = "Christoffer Bohnzen Hansen" //Your name written as a string
    exercise6(myName) //myName is used as the argument for the fullName parameter

    //EXERCISE 7
    val myGrade = 67 //Your grade as an integer
    exercise7(myGrade) //myGrade is used as the argument for the grade parameter

    //EXERCISE 8
    val stringList: List<String> = listOf("one", "two", "three", "four") //List of strings
    val listLength: Int = 3 //The minimum required length of each string in the list above
    filterWordsByLength(stringList, listLength) //stringList and listLength are used as arguments for the list and length parameters

    println(filterWordsByLength(stringList, listLength))
}

fun exercise1(age:Int?) { //Age parameter is set to be an integer, since we don't need decimals or other characters - ? is used to allow age to have a null value
    if (age != null) { //If value isn't null then it runs the age check
        if (age >= 18) {
            println("You are old enough to vote") //Prints "You are old enough" only if the user is 18 years or older
        } else {
            println("You are not old enough to vote") //Prints "You are not old enough" if user is under 18
        }
    } else { //If age is null the function prints the code below
        println("This is not a valid age")
    }
}

fun exercise2(numbers: List<Int>) {
    val sortedMax: List<Int> = numbers.sortedDescending() //.sortedDescending() is used to get the numbers from largest to lowest
    val sortedMin: List<Int> = numbers.sortedDescending().reversed() //.sortedDescending().reversed() is used to get numbers from lowest to largest

    val maxValue: Int = sortedMax[0] //maxValue and minValue is used to get only the first number in the list for both max and min..
    val minValue: Int = sortedMin[0] //.. by only taking the first index of each of the sorted variables

    println(maxValue)
    println(minValue)
}

fun calculateAverage(numbers: List<Int>) {
    var totalNumber: Int = 0 //totalNumber is used to get the total value of numbers in the forEach loop

    numbers.map { element ->
        totalNumber += element //Adds each element in the list to the totalNumber variable to get the total value of numbers
    }

    val averageNumber: Double = (totalNumber / numbers.count()).toDouble() //averageNumber is set to be a double in case the average isn't a whole number

    println(averageNumber)
}

fun exercise4(uncheckedCPR: Long) {
    val convertedCPR: List<Int> = uncheckedCPR.toString().map {it.toString().toInt()} //Converts uncheckedCPR to a List<Int> using .map
    val lengthOfCPR: Int = convertedCPR.size //gets the length of the convertedCPR list

    val firstNumber: Int = convertedCPR[0] //Gets the zeroth index of convertedCPR
    val secondNumber: Int = convertedCPR[1] //Gets the first index of convertedCPR
    val thirdNumber: Int = convertedCPR[2] //Gets the second index of convertedCPR
    val fourthNumber: Int = convertedCPR[3] //Gets the third index of convertedCPR

    val dayInCPR: Int = "$firstNumber$secondNumber".toInt() //Combines the first two numbers of the CPR number
    val monthInCPR: Int = "$thirdNumber$fourthNumber".toInt() //Combines the third and fourth number of the CPR number


    if (lengthOfCPR == 10 && dayInCPR <= 31 && monthInCPR <= 12) { //Checks if the length of the CPR is exactly 10, the first two numbers is equal to or less than 31 and the month is equal to or less tan 12
        println("$uncheckedCPR This is a CPR number") //Prints the entire CPR number and confirms it's validity
    } else {
        println("$uncheckedCPR This is not a CPR number") //Prints the entire CPR number and denies it's validity
    }
}

fun exercise5() {
    for (i in 1..100) { //Loops through all numbers between and including 1 to 100
        if (i % 3 == 0 && i % 5 != 0) { //Checks if the number is multiple by 3 and isn't multiple by five
            println("Fizz")
        } else if (i % 3 != 0 && i % 5 == 0) { //Checks if the number isn't multiple by 3 and is multiple by 5
            println("Buzz")
        } else if (i % 3 == 0) { //Checks if number is both multiple by 3 and 5. No need to add an "&&" statement, since all remaining numbers being checked are multiple by both 3 and 5..
            println("FizzBuzz") //..You can interchange both 3 and 5 in the else if statement, since all remaining numbers that are true for either number is true for both
        } else {
            println(i) //Prints all remaining numbers that aren't multiple by either 3 or 5
        }
    }
}

fun exercise6(fullName: String) {
    val separatedName: List<String> = fullName.split(" ").toList() //Separates each name where there is a space
    val highestIndex: Int = separatedName.size - 1 //Gets the highest index of the separatedName list

    val lastName: String =  separatedName[highestIndex] //Takes the string with the highest index, which correlates to the lastname
    var abbreviatedNames: String = "" //abbreviatedNames is used to store the first letter of each name other than the lastname

    separatedName.map { element -> //Runs through each name in the separatedName list
        if (element != lastName) { //Checks if the element is any other name than the last name
            val firstLetter = element[0] //Gets the first letter of the element
            abbreviatedNames += "$firstLetter. " //Updates the abbreviatedNames variable with the first letter of the element
        }
    }

    val signatureName: String = "$abbreviatedNames$lastName" //signatureName is the completed name with both abbreviated names and the last name

    println(signatureName)
}

fun exercise7(grade: Int) {
    var letterGrade: String = "" //letterGrade is used to store the letter corresponding to the grade

    if (grade in 90..100) { //if and else if statements check which letter to assign the letterGrade variable based on the grade
        letterGrade = "A"
    } else if (grade in 80..89) {
        letterGrade = "B"
    } else if (grade in 70..79) {
        letterGrade = "C"
    } else if (grade in 60..69) {
        letterGrade = "D"
    } else if (grade in 0..60){
        letterGrade = "F"
    } else {
        letterGrade = "Error in grade. Check your grade again"
    }

    println(letterGrade)
}

fun filterWordsByLength(list: List<String>, length: Int): List<String> {
    val longList: List<String> = list.filter {it.length > length} //longList used as lambda function to filter the length of each string in the list

    return longList
}