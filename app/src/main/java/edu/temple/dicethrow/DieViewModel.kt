package edu.temple.dicethrow

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class DieViewModel : ViewModel() {

    private var dieSides: Int = 6
    private var currentRoll = MutableLiveData<Int>()


    fun throwDie(){
        currentRoll.value = Random.nextInt(1,(dieSides) + 1 )
        //return currentRoll.toString()
        //dieTextView.text = currentRoll.toString()
    }

    fun getCurrentRoll(): LiveData<Int>{
        return currentRoll
    }


    fun setSides(sides: Int){
        dieSides = sides
    }

}