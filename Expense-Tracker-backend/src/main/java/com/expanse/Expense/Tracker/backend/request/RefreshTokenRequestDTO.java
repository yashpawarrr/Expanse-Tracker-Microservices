package com.expanse.Expense.Tracker.backend.request;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor nstructor
public class RefreshTokenRequestDTO {
    private String token;
}