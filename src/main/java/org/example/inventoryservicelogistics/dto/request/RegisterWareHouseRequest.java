package org.example.inventoryservicelogistics.dto.request;

import com.mongodb.lang.NonNull;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterWareHouseRequest {

    @NotBlank
    @Size(min = 4, max = 35, message = "Name length of the warehouse should be at least 4 and max 35")
    private String name;

    @NotBlank
    @Size(min = 4, max = 35, message = "Address name length of the warehouse should be at least 4 and max 35")
    private String location;

    @Valid
    @NotNull
    private VolumeRequest volume;

    @NotNull
    @Positive(message = "Weight cannot be negative")
    private double maxWeight;
}
