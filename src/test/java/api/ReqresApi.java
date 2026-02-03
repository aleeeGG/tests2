package api;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.*;
import java.util.Map;

public interface ReqresApi {
    String key = "x-api-key: reqres_e71031611b5443488ef27ff5da649efd";

    @Headers(key)
    @GET("api/users")
    Call<ResponseBody> getUsers(@Query("page") int page);

    @Headers(key)
    @GET("api/users/{id}")
    Call<ResponseBody> getUserId(@Path("id") int id);

    @Headers(key)
    @POST("api/register")
    Call<ResponseBody> register(@Body Map<String, String> body);

    @Headers(key)
    @POST("api/register")
    Call<ResponseBody> login(@Body Map<String, String> body);

    @Headers(key)
    @PUT("api/users/{id}")
    Call<ResponseBody> update(@Path("id") int id, @Body Map<String, String> body);

    @Headers(key)
    @DELETE("api/users/{id}")
    Call<ResponseBody> delete(@Path("id") int id);

    @Headers(key)
    @GET("api/unknown")
    Call<ResponseBody> getResources();

    @Headers(key)
    @GET("api/unknown/{id}")
    Call<ResponseBody> getResourceById(@Path("id") int id);

    @Headers(key)
    @GET("api/unknown")
    Call<ResponseBody> getProducts();

    @Headers(key)
    @GET("api/unknown/{id}")
    Call<ResponseBody> getProductById(@Path("id") int id);


}
