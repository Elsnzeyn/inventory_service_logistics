package org.example.inventoryservicelogistics.dto.request;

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
public class OrderRequest {

    @NotBlank
    @Size(min = 5, max = 12)
    private String orderId;

    @NotNull
    @Positive(message = "height annot be negative")
    private double height;

    @NotNull
    @Positive(message = "length annot be negative")
    private double length;

    @NotNull
    @Positive(message = "width annot be negative")
    private double width;

    @NotNull
    @Positive(message = "weight annot be negative")
    private double weight;
}
