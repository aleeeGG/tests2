package tests;

import api.RetrofitClient;
import okhttp3.ResponseBody;
import org.junit.jupiter.api.Test;
import retrofit2.Response;

import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class RegisterUserTest {

    @Test
    void registerUser200() throws Exception{
        var api = RetrofitClient.api();

        Map<String,String> body = new HashMap<>();

        body.put("email", "eve.holt@reqres.in");
        body.put("password", "pistol");

        Response<ResponseBody> response = api.register(body).execute();

        assertThat(response.code()).isEqualTo(200);
        assertThat(response.body()).isNotNull();
    }

    @Test
    void registerUserNonePass400() throws Exception{
        var api = RetrofitClient.api();

        Map<String,String> body = new HashMap<>();

        body.put("email", "eve.holt@reqres.in");

        Response<ResponseBody> response = api.register(body).execute();
        String error = response.errorBody().string();

        assertThat(response.code()).isEqualTo(400);
        assertThat(response.errorBody()).isNotNull();
        assertThat(error).contains("error");
    }
}
