package com.example.memo.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.memo.dto.MemoCreateRequest;
import com.example.memo.dto.MemoUpdateRequest;
import com.example.memo.entity.Memo;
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
    public Memo getById(Long id) {
        return memoRepository.findById(id).orElse(null);
    }

    @Transactional
    public Memo update(Long id,MemoUpdateRequest request){
        Memo memo = memoRepository.findById(id).orElse(null);
        if (memo == null) {
            return null; // 今はエラーハンドリングしない
        }

        memo.update(
            request.title(),
            request.content()
        );

        return memo;
    }

    @Transactional
    public void delete(Long id) {
        Memo memo = memoRepository.findById(id).orElse(null);
        if (memo == null) {
            return;
        }

        memo.delete();
    }
}
