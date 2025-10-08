package com.example.babycare.Clases;


import com.example.babycare.BabyGetStruct;
import com.example.babycare.Clases.Vaccination;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ApiUser {
    @POST("user/registerUser")
    Call<User> REGISTER_CALL(@Body User user);





    @FormUrlEncoded
    @POST("user/loginUser")
    Call<LoginResponse> LOGIN_CALL(
            @Field("correo_electronico") String correo_electronico,
            @Field("contrasena") String contrasena
    );


    @GET("user/showUserInformation/{userId}")
    Call<LoginResponse> getUserInformation(
            @Header("Authorization") String token,
            @Path("userId") String userId
    );





    @GET("/baby/showBaby/{userId}")
    Call<Baby> getBabyInformation(
            @Header("Authorization") String authHeader,
            @Path("userId") String userId
    );

    @GET("/baby/showBabyForCaregiver/{userId}/{babyId}")
    Call<Baby> showBabyForCaregiver(
            @Header("Authorization") String authHeader,
            @Path("userId") String userId,
            @Path("babyId") String babyId
    );

    @PUT("/baby/updateBaby/{id}")
    Call<BabyResponse> updateBabyInformation(
            @Header("Authorization") String authHeader,
            @Path("id") String id,
            @Body BabyResponse babyResponse
    );


    @POST("/baby/registerBaby/{userId}")
    Call<BabyResponse> registerBaby(
            @Header("Authorization") String authHeader,
            @Path("userId") String userId,
            @Body BabyResponse babyResponse
    );


    @PUT("user/updateUser/{userId}")
    Call<User> updateUser(
            @Header("Authorization") String token,
            @Path("userId") String userId,
            @Body User user
    );






    @GET("/growth/showGrowthData/{userId}")
    Call<GrowthResponse> getGrowthRecords(
            @Header("Authorization") String token,
            @Path("userId") String userId
    );


    @GET("/growth/showGrowthDataForCaregiver/{userId}/{babyId}")
    Call<GrowthResponse> showGrowthDataForCaregiver(
            @Header("Authorization") String token,
            @Path("userId") String userId,
            @Path("babyId") String babyId
    );

    @PUT("/growth/updateGrowth/{userId}")
    Call<Void> updateGrowthRecord(
            @Header("Authorization") String token,
            @Path("userId") String userId,
            @Body GrowthUpdate growthUpdate
    );

    @POST("/growth/registerGrowth/{userId}")
    Call<Void> createGrowthRecord(
            @Header("Authorization") String authToken,
            @Path("userId") String userId,
            @Body GrowthRegister growthRegister
    );

    @GET("/lactation/showLactationData/{userId}")
    Call<LactationResponse> getLactationData(
            @Header("Authorization") String token,
            @Path("userId") String userId
    );

    @GET("/lactation/showLactationDataForCaregiver/{userId}/{babyId}")
    Call<LactationResponse> showLactationDataForCaregiver(
            @Header("Authorization") String token,
            @Path("userId") String userId,
            @Path("babyId") String babyId
    );

    @POST("/lactation/registerLactation/{userId}")
    Call<LactationResponse> postLactationData(
            @Header("Authorization") String token,
            @Path("userId") String userId,
            @Body LactationData lactationData
    );

    @PUT("/lactation/updateLactation/{userId}")
    Call<Void> updateLactationData(
            @Header("Authorization") String token,
            @Path("userId") String userId,
            @Body LactationUpdate lactationUpdate
    );



    @POST("vaccination/registerVaccination/{userId}/{tipo_vacuna}/{dosis}")
    Call<VaccinationResponse> registerVaccine(
            @Header("Authorization") String authorization,
            @Path("userId") String userId,
            @Path("tipo_vacuna") int tipoVacuna,
            @Path("dosis") int dosis,
            @Body Vaccination request
    );

    @GET("temperature/historyTemperature/{userId}")
    Call<TemperatureResponse> getTemperatureData(
            @Header("Authorization") String token,
            @Path("userId") String userId
    );


    @GET("temperature/historyTemperatureForCaregiver/{userId}/{babyId}")
    Call<TemperatureResponse> historyTemperatureForCaregiver(
            @Header("Authorization") String token,
            @Path("userId") String userId,
            @Path("babyId") String babyId
    );

    @GET("/sound/historySound/{userId}")
    Call<SoundResponse> getSoundData(
            @Header("Authorization") String token,
            @Path("userId") String userId
    );

    @GET("/sound/historySoundForCaregiver/{userId}/{babyId}")
    Call<SoundResponse> historySoundForCaregiver(
            @Header("Authorization") String token,
            @Path("userId") String userId,
            @Path("babyId") String babyId
    );


    @PUT("vaccination/updateVaccination/{userId}/{tipo_vacuna}/{dosis}")
    Call<VaccinationResponses> updateVaccination(

            @Header("Authorization") String authorization,
            @Path("userId") String userId,
            @Path("tipo_vacuna") int tipoVacuna,
            @Path("dosis") int dosis,
            @Body VaccinationUpdate request
    );


    @GET("vaccination/showVaccination/{userId}/{tipo_vacuna}/{dosis}")
    Call<VaccinationResponse> showVaccination(

            @Header("Authorization") String authorization,
            @Path("userId") String userId,
            @Path("tipo_vacuna") int tipoVacuna,
            @Path("dosis") int dosis

    );


    @GET("vaccination/showVaccinationForCaregiver/{userId}/{babyId}/{tipo_vacuna}/{dosis}")
    Call<VaccinationResponse> showVaccinationForCaregiver(

            @Header("Authorization") String authorization,
            @Path("userId") String userId,
            @Path("babyId") String babyId,
            @Path("tipo_vacuna") int tipoVacuna,
            @Path("dosis") int dosis

    );

    @POST("user/showBabyIdForCaregiver/{userId}")
    Call<CaregiverResponse> showBabyIdForCaregiver(
            @Header("Authorization") String authorization,
            @Path("userId") String userId,
            @Body Caregiver caregiver
    );




    @GET("/broadcast/broadcastBaby/{userId}")
    Call<BroadcastBabyResponse> broadcastBaby(
            @Header("Authorization") String token,
            @Path("userId") String userId
    );


    @GET("/broadcast/broadcastBabyForCaregiver/{userId}/{babyId}")
    Call<BroadcastBabyResponse> broadcastBabyForCaregiver(
            @Header("Authorization") String token,
            @Path("userId") String userId,
            @Path("babyId") String babyId
    );



}

