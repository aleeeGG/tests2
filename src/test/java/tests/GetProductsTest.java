package tests;

import api.RetrofitClient;
import okhttp3.ResponseBody;
import org.junit.jupiter.api.Test;
import retrofit2.Response;

import static org.assertj.core.api.Assertions.assertThat;

public class GetProductsTest {
    @Test
    void getProducts200() throws Exception {
        var api = RetrofitClient.api();

        Response<ResponseBody> response = api.getProducts().execute();

        assertThat(response.code()).isEqualTo(200);
        assertThat(response.body()).isNotNull();

        String json = response.body().string();
        assertThat(json).contains("\"data\"");
    }

    @Test
    void getProductId200() throws Exception {
        var api = RetrofitClient.api();

        Response<ResponseBody> response = api.getProductById(2).execute();

        assertThat(response.code()).isEqualTo(200);
        assertThat(response.body()).isNotNull();

        String json = response.body().string();
        assertThat(json).contains("\"data\"");
    }

    @Test
    void getProductById404() throws Exception {
        var api = RetrofitClient.api();

        Response<ResponseBody> response = api.getProductById(9999).execute();

        assertThat(response.code()).isEqualTo(404);
    }
}
