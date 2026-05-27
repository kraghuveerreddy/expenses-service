package com.learning.expensesservice.mapper;

import com.learning.expensesservice.dto.request.RequestDto;
import com.learning.expensesservice.dto.response.ResponseDto;
import com.learning.expensesservice.entity.Item;

public class ItemMapper {

    public static Item convertToItem(RequestDto requestDto) {
        Item item = new Item();
        item.setName(requestDto.getName());
        item.setQuantity(requestDto.getQuantity());
        item.setPrice(requestDto.getPrice());
        return item;
    }

    public static ResponseDto convertToResponseDto(Item item) {
        ResponseDto responseDto = new ResponseDto();
        responseDto.setId(item.getId());
        responseDto.setName(item.getName());
        responseDto.setQuantity(item.getQuantity());
        responseDto.setPrice(item.getPrice());
        responseDto.setSpentOn(item.getSpentOn());
        responseDto.setCreatedTimeStamp(item.getCreatedTimeStamp());
        responseDto.setUpdatedTimeStamp(item.getUpdatedTimeStamp());
        return  responseDto;
    }
}
