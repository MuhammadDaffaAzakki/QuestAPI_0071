package com.example.localrestapi.apiservice

import com.example.localrestapi.modeldata.DataSiswa
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ServiceApiSiswa {
    @GET("bacateman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @GET("bacateman.php/{id}")
    suspend fun getSatuSiswa(@Path("id") id: Int): DataSiswa

    @POST("insertTM.php")
    suspend fun postSiswa(@Body dataSiswa: DataSiswa): Response<Void>

    @PUT("editTM.php/{id}")
    suspend fun editSatuSiswa(@Path("id") id: Int, @Body dataSiswa: DataSiswa): Response<Void>

    @DELETE("deleteTM.php/{id}")
    suspend fun hapusSatuSiswa(@Path("id") id: Int): Response<Void>
}
