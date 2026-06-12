package com.learning.expensesservice.service;

import com.learning.expensesservice.dto.request.RequestDto;
import com.learning.expensesservice.dto.response.BalanceSheet;
import com.learning.expensesservice.dto.response.ResponseDto;
import com.learning.expensesservice.entity.Item;
import com.learning.expensesservice.exception.ItemNotFoundException;
import com.learning.expensesservice.mapper.ItemMapper;
import com.learning.expensesservice.repository.ItemRepository;

import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    public ItemServiceImpl(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public Long addItem(RequestDto requestDto) {
        Item item = ItemMapper.convertToItem(requestDto);
        Item savedItem = itemRepository.save(item);
        log.info("Item added successfully: {}", savedItem.getId());
        return savedItem.getId();
    }

    @Override
    public ResponseDto getItem(Long id) {
        Item item = itemRepository.findById(id).orElseThrow(() -> new ItemNotFoundException("Item not found"));
        return ItemMapper.convertToResponseDto(item);
    }

    @Override
    public List<ResponseDto> getItems() {
        List<Item> itemList = itemRepository.findAll();
        return itemList.stream()
                .map(ItemMapper::convertToResponseDto)
                .toList();
    }

    @Override
    public void deleteItem(Long id) {
    }

    @Override
    public ResponseDto updateItem(Long id, RequestDto requestDto) {
        return null;
    }

    @Override
    public BalanceSheet getExpenses() {
        List<Item> itemList = itemRepository.findAll();
        double salary = 250000.00;
        double spent = 0.0;
        for (Item item : itemList) {
            spent = spent + item.getPrice();
        }
        double balance = 0.0;
        if (spent < salary) {
            balance = salary - spent;
        } else {
            balance = spent - salary;
        }
        List<ResponseDto> list = itemList.stream().map(ItemMapper::convertToResponseDto).toList();
        return new BalanceSheet(
                list,
                spent,
                balance);
    }
}
