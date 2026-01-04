package com.example.memo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.memo.dto.MemoCreateRequest;
import com.example.memo.dto.MemoUpdateRequest;
import com.example.memo.entity.Memo;
import com.example.memo.exception.MemoNotFoundException;
import com.example.memo.repository.MemoRepository;

@Service
public class MemoService {

    private final MemoRepository memoRepository;

    public MemoService(MemoRepository memoRepository){
        this.memoRepository = memoRepository;
    }
    
    @Transactional
    public Memo create(MemoCreateRequest request){
        Memo memo = Memo.create(request.title(),request.content());
        return memoRepository.save(memo);
    }

    @Transactional(readOnly = true)
    public List<Memo> getAll() {
        return memoRepository.findAllNotDeleted();
    }

    @Transactional(readOnly = true)
    public Memo getById(Long id) {
        return memoRepository.findByIdAndNotDeleted(id)
            .orElseThrow(() -> new MemoNotFoundException(id));
    }

    @Transactional
    public Memo update(Long id, MemoUpdateRequest request){
        Memo memo = memoRepository.findByIdAndNotDeleted(id)
            .orElseThrow(() -> new MemoNotFoundException(id));

        memo.update(
            request.title(),
            request.content()
        );

        return memo;
    }

    @Transactional
    public void delete(Long id) {
        Memo memo = memoRepository.findByIdAndNotDeleted(id)
            .orElseThrow(() -> new MemoNotFoundException(id));

        memo.delete();
    }
}
