package com.learning.expensesservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ResponseDto {
    private Long id;
    private String name;
    private Integer quantity;
    private Double price;
    private LocalDateTime spentOn;
    private LocalDateTime createdTimeStamp;
    private LocalDateTime updatedTimeStamp;
}
