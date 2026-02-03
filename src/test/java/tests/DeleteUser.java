package tests;

import api.RetrofitClient;
import okhttp3.ResponseBody;
import org.junit.jupiter.api.Test;
import retrofit2.Response;

import static org.assertj.core.api.Assertions.assertThat;

public class DeleteUser {

    @Test
    void deleteUserId200() throws Exception {
        var api = RetrofitClient.api();

        Response<ResponseBody> response = api.delete(1).execute();

        assertThat(response.code()).isEqualTo(204);
        assertThat(response.body()).isNull();
    }
}
