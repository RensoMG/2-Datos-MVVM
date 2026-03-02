package com.tuapp.datos_mvvm

class MoodViewModel : ViewModel {
    private val emoji=MutableLiveData("▼")
    val emoji:LiveData<String>get()=_emoji

    private val_color=MutableLiveData("#FFFFFF")
    val color: LiveData<String>get() =_color

    fun cambiarModo(feliz: Boolean) {
        if(feliz){
            _emoji.value="ae"; _color.value="#FFEB3B"
        }else{
            _emoji.value="qe"; _color.value="#F44336"
        }
    }
}