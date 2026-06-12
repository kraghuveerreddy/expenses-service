package com.learning.expensesservice.controller;

import com.learning.expensesservice.dto.request.RequestDto;
import com.learning.expensesservice.dto.response.BalanceSheet;
import com.learning.expensesservice.dto.response.ResponseDto;
import com.learning.expensesservice.service.ItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/expenses")
@Tag(name = "ITEM API", description = "Operations related to ITEMS")
public class ItemController {

    private final static Logger LOGGER = LoggerFactory.getLogger(ItemController.class);

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @Operation(
            method = "GET",
            description = "API to Ping Check")
    @ApiResponse(
            responseCode = "201",
            description = "Ping Checked Successfully"
    )
    @GetMapping("/pingCheck")
    public ResponseEntity<?> pingCheck() {
        return ResponseEntity.status(HttpStatus.OK).body("Ok");
    }

    @PostMapping(value = "/addItem",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    public ResponseEntity<Long> addItem(@Valid @RequestBody RequestDto requestDto) {
        log.info("Received request for add item RequestDto {}", requestDto);
        Long id = itemService.addItem(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(id);
    }

    @GetMapping(value = "/v1/itemList",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<List<ResponseDto>> getAllItems() {
        MDC.put("correlation-id", UUID.randomUUID().toString());
        LOGGER.info("getAllItems");
        MDC.clear();
        List<ResponseDto> items = itemService.getItems();
        return ResponseEntity.status(HttpStatus.OK).body(items);
    }

    @Operation(
            method = "GET",
            description = "Fetch the Items greater than 7000"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Fetched Successfully"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Items Not Found"
    )
    @GetMapping(
            value = "/v2/itemList",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    public ResponseEntity<List<ResponseDto>> getAllItemsNew() {
        List<ResponseDto> items = itemService.getItems();
        List<ResponseDto> list = items.stream().filter(responseDto -> responseDto.getPrice() >= 7000).toList();
        return ResponseEntity.status(HttpStatus.OK).body(list);
    }

    @Operation(
            method = "GET",
            description = "Fetch the Balance Amount"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Fetched"
    )
    @GetMapping(value = "/balance",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    public ResponseEntity<BalanceSheet> getBalanceSheet() {
        LOGGER.debug("getBalanceSheet");
        BalanceSheet balanceSheet = itemService.getExpenses();
        return ResponseEntity.status(HttpStatus.OK).body(balanceSheet);
    }

    @Operation(
            method = "Get"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Item Fetched Successfully"
    )
    @ApiResponse(responseCode = "404", description = "Item Not Found")
    @GetMapping("/getItem/{id}")
    public ResponseEntity<?> getItem(@Parameter(description = "Item ID to be Fetch") @PathVariable Long id) {
        log.info("Request received to getItem by id {}", id);
        ResponseDto responseDto = itemService.getItem(id);
        return ResponseEntity.status(HttpStatus.OK).body(responseDto);
    }
}
