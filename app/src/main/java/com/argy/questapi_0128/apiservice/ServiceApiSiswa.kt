package com.argy.questapi_0128.apiservice

import com.argy.questapi_0128.modeldata.DataSiswa
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface ServiceApiSiswa {
    @GET("bacateman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @GET("baca1teman.php/{id}")
    suspend fun getSatuSiswa(@Query("id") id: Int): DataSiswa

    @POST("insertTM.php")
    suspend fun postSiswa(@Body dataSiswa: DataSiswa):retrofit2
    .Response<Void>

    @PUT("editTM.php{id")
    suspend fun editSatuSiswa(@Query("id") id: Int,@Body dataSiswa: DataSiswa): retrofit2.Response<Void>

    @DELETE("deleteTM.php/{id")
    suspend fun hapusSatuSiswa(@Query("id") id: Int):retrofit2.Response<Void>
}
