package tests;

import api.RetrofitClient;
import okhttp3.ResponseBody;
import org.junit.jupiter.api.Test;
import retrofit2.Response;

import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginUserTest {

    @Test
    void loginUser200() throws Exception{
        var api = RetrofitClient.api();

        Map<String,String> body = new HashMap<>();

        body.put("email", "eve.holt@reqres.in");
        body.put("password", "cityslicka");

        Response<ResponseBody> response = api.login(body).execute();

        assertThat(response.code()).isEqualTo(200);
        assertThat(response.body()).isNotNull();
    }
    @Test
    void loginUserNonePass400() throws Exception{
        var api = RetrofitClient.api();

        Map<String,String> body = new HashMap<>();

        body.put("email", "eve.holt@reqres.in");

        Response<ResponseBody> response = api.login(body).execute();
        String error = response.errorBody().string();

        assertThat(response.code()).isEqualTo(400);
        assertThat(response.errorBody()).isNotNull();
        assertThat(error).contains("error");
    }
}
