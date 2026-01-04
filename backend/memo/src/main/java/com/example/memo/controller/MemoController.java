package com.example.memo.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.memo.dto.MemoCreateRequest;
import com.example.memo.dto.MemoResponse;
import com.example.memo.dto.MemoUpdateRequest;
import com.example.memo.service.MemoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/memos")
public class MemoController {

    private final MemoService memoService;

    public MemoController(MemoService memoService){
        this.memoService = memoService;
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemoResponse create(@Valid @RequestBody MemoCreateRequest request) {
        return MemoResponse.from(memoService.create(request));
    }

    @GetMapping
    public List<MemoResponse> getAll() {
        return memoService.getAll().stream()
            .map(MemoResponse::from)
            .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public MemoResponse get(@PathVariable Long id) {
        return MemoResponse.from(memoService.getById(id));
    }
    
    @PutMapping("/{id}")
    public MemoResponse update(@PathVariable Long id, @Valid @RequestBody MemoUpdateRequest request) {
        return MemoResponse.from(memoService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        memoService.delete(id);
    }
}
