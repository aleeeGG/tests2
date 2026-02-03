package tests;

import api.RetrofitClient;
import okhttp3.ResponseBody;
import org.junit.jupiter.api.Test;
import retrofit2.Response;

import static org.assertj.core.api.Assertions.assertThat;

public class GetResourceTest {

    @Test
    void getResources200() throws Exception {
        var api = RetrofitClient.api();

        Response<ResponseBody> response = api.getResources().execute();

        assertThat(response.code()).isEqualTo(200);
        assertThat(response.body()).isNotNull();

        String json = response.body().string();
        assertThat(json).contains("\"data\"");
    }

    @Test
    void getResourceId200() throws Exception {
        var api = RetrofitClient.api();

        Response<ResponseBody> response = api.getResourceById(2).execute();

        assertThat(response.code()).isEqualTo(200);
        assertThat(response.body()).isNotNull();

        String json = response.body().string();
        assertThat(json).contains("\"data\"");
    }

    @Test
    void getResourceById404() throws Exception {
        var api = RetrofitClient.api();

        Response<ResponseBody> response = api.getResourceById(9999).execute();

        assertThat(response.code()).isEqualTo(404);
    }


}
