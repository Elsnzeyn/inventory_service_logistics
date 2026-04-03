package org.example.inventoryservicelogistics.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolumeRequest {

    @NotNull
    @Positive(message = "height annot be negative")
    private double height;

    @NotNull
    @Positive(message = "length annot be negative")
    private double length;

    @NotNull
    @Positive(message = "width annot be negative")
    private double width;

}
