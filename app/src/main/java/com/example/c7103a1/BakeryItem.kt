package com.example.c7103a1

//Challenge 1
class BakeryItem (
    val name: String,
    val sold: Double,
    val price: Double,
){
    //Challenge 2
    fun revenue(): Double{
        return sold * price
    }

}