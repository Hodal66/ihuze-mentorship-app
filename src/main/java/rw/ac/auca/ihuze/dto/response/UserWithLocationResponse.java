package rw.ac.auca.ihuze.dto.response;

public class UserWithLocationResponse {
    private UserResponse user;
    private String province;
    private String district;

    public UserResponse getUser() { return user; }
    public void setUser(UserResponse user) { this.user = user; }

    public String getProvince() { return province; }
    public void setProvince(String province) { this.province = province; }

    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
}