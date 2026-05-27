package com.learning.expensesservice.dto.response;

import java.util.List;

public record BalanceSheet(List<ResponseDto> responseDtoList,Double spentAmount, Double balanceAmount) {
}
