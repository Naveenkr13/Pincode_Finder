package apifile;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface apigetdetail {
    @GET("/pincode/{pincode}")
    Call<List<apimodel>> getpincode(
            @Path("pincode") String pincode) ;
}
