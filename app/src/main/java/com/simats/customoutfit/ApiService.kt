package com.simats.customoutfit

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.*

interface ApiService {

    // ---------- LOGIN ----------
    @FormUrlEncoded
    @POST("login.php")
    fun login(
        @Field("email") email: String,
        @Field("password") password: String
    ): Call<LoginResponse>

    // ---------- REGISTER ----------
    @FormUrlEncoded
    @POST("register.php")
    fun registerUser(
        @Field("username") username: String,
        @Field("email") email: String,
        @Field("phone") phone: String,
        @Field("password") password: String,
        @Field("address") address: String,
        @Field("user_type") userType: String
    ): Call<RegisterResponse>

    // ---------- FABRICS ----------
    @GET("get_fabrics.php")
    fun getFabrics(): Call<FabricResponse>

    @Multipart
    @POST("add_fabric.php")
    fun addFabric(
        @Part("name") name: RequestBody,
        @Part("type") type: RequestBody,
        @Part("price") price: RequestBody,
        @Part("description") description: RequestBody,
        @Part image: MultipartBody.Part
    ): Call<CommonResponse>

    @FormUrlEncoded
    @POST("delete_fabric.php")
    fun deleteFabric(@Field("id") id: Int): Call<CommonResponse>

    // ---------- GENERIC ITEMS (Clothes, Necks, Sleeves) ----------
    @FormUrlEncoded
    @POST("get_items.php")
    fun getItems(@Field("category") category: String): Call<ItemResponse>

    @Multipart
    @POST("add_item.php")
    fun addItem(
        @Part("category") category: RequestBody,
        @Part("name") name: RequestBody,
        @Part("type") type: RequestBody,
        @Part("price") price: RequestBody,
        @Part("description") description: RequestBody,
        @Part image: MultipartBody.Part
    ): Call<CommonResponse>

    @FormUrlEncoded
    @POST("delete_item.php")
    fun deleteItem(
        @Field("category") category: String,
        @Field("id") id: Int
    ): Call<CommonResponse>
}
