package com.learning.expensesservice.service;

import com.learning.expensesservice.dto.request.RequestDto;
import com.learning.expensesservice.dto.response.BalanceSheet;
import com.learning.expensesservice.dto.response.ResponseDto;

import java.util.List;

public interface ItemService {
    Long addItem(RequestDto requestDto);
    ResponseDto getItem(Long id);
    List<ResponseDto> getItems();
    void deleteItem(Long id);
    ResponseDto updateItem(Long id, RequestDto requestDto);
    BalanceSheet getExpenses();
}
