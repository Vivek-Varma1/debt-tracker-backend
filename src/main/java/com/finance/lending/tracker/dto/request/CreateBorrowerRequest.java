package com.finance.lending.tracker.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateBorrowerRequest {


    @NotBlank(message = "Borrower name must not be blank")
    @Size(min = 2, max = 100, message = "Borrower name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Mobile number must not be blank")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Mobile number must be exactly 10 digits"
    )
    private String mobileNumber;

    @NotBlank(message = "Email must be given for mailing purpose")

    private String email;
}
