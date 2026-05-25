package btvn.ex4.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class PromotionRequestDTO {

    @NotBlank(message = "Code không được để trống")
    private String code;

    @NotNull(message = "discountPercent không được null")
    @Min(value = 1, message = "discountPercent tối thiểu là 1")
    @Max(value = 100, message = "discountPercent tối đa là 100")
    private Integer discountPercent;

    @NotNull(message = "isActive không được null")
    private Boolean isActive;
}