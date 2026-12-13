
package com.sachin.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public  class UserRequest {

        @NotBlank(message = "Name is required")
        @Size(max = 100, message = "Name cannot be longer than 100 characters")
      private   String name;

        @NotBlank(message = "Email is required")
        @Email(message = "Please provide a valid email")
      private   String email;

        @NotBlank(message = "Please enter your phone number")
        @Size(min = 10, max = 12, message = "Phone number must be between 10 and 12 characters")
         private  String number;
}
