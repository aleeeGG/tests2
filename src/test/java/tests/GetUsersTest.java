package tests;

import api.RetrofitClient;
import okhttp3.ResponseBody;
import org.junit.jupiter.api.Test;
import retrofit2.Response;

import static org.assertj.core.api.Assertions.assertThat;

class GetUsersTest {

    @Test
    void getUsers200() throws Exception {

        var api = RetrofitClient.api();

        Response<ResponseBody> response = api.getUsers(1).execute();

        assertThat(response.code()).isEqualTo(200);
        assertThat(response.body()).isNotNull();

        String json = response.body().string();

        assertThat(json).contains("\"page\":1");
        assertThat(json).contains("\"data\"");
    }

    @Test
    void getUserId200() throws Exception {

        var api = RetrofitClient.api();

        Response<ResponseBody> response = api.getUserId(1).execute();

        assertThat(response.code()).isEqualTo(200);
        assertThat(response.body()).isNotNull();

        String json = response.body().string();

        assertThat(json).contains("\"data\"");
    }

    @Test
    void getUserId404() throws Exception {

        var api = RetrofitClient.api();

        Response<ResponseBody> response = api.getUserId(9999).execute();
        String error = response.errorBody().string();

        assertThat(response.code()).isEqualTo(404);
    }
}
