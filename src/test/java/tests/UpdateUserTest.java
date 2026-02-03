package tests;

import api.RetrofitClient;
import okhttp3.ResponseBody;
import org.junit.jupiter.api.Test;
import retrofit2.Response;

import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class UpdateUserTest {

    @Test
    void updateUser200() throws Exception{
        var api = RetrofitClient.api();

        Map<String,String> body = new HashMap<>();

        body.put("name", "morpheus");
        body.put("job", "zion resident");

        Response<ResponseBody> response = api.update(2, body).execute();

        assertThat(response.code()).isEqualTo(200);
        assertThat(response.body()).isNotNull();
    }
}
