package messageApp.MessageAppDemo.Dto;

public enum Userstatus {
          
      ONLINE("online"),
      OFFLINE("OFFLINE");

      private final String status;
      Userstatus(String status)
      {
          this.status=status;
      }

      String getdata()
      {
        return status;
      }


}
