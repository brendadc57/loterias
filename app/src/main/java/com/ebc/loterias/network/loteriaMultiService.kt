package com.ebc.loterias.network

import retrofit2.http.GET
import retrofit2.http.Query

interface loteriaMultiService {

    //https://loteriasvarias.onrender.com/loteria
    @GET("loteria")
    suspend fun  generarNumeros() : List<Int>

    //https://loteriasvarias.onrender.com/adivina?intento=1
    @GET("adivina")
    suspend fun verificarIntento(@Query("intento") intento:Int) : String

    //https://loteriasvarias.onrender.com/horoscopo?signo=12
    @GET("horoscopo")
    suspend fun obtenerHoroscopo(@Query("signo") signo:Int) :String
}