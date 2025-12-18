package co.edu.uniquindio.apirestusuarios.dto;
import jakarta.validation.constraints.*;

public class UserRequest {
    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 50)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotNull(message = "Age is required")
    @Min(value = 15)
    @Max(value = 120)
    private Integer age;

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public Integer getAge(){
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
