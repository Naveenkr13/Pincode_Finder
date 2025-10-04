package apifile;

import java.util.List;

public class apimodel {
    private String Status;
    private String Message;
    private List<PostOffice> PostOffice;

    public String getStatus() { return Status; }
    public String getMessage() { return Message; }
    public List<PostOffice> getPostOffice() { return PostOffice; }
}
