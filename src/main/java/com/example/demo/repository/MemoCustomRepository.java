package com.example.demo.repository;

import com.example.demo.entity.Memo;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.data.jpa.repository.Modifying;

public interface MemoCustomRepository {

    // 구현체가 구현할 추상 메서드 선언
    @Transactional
    @Modifying
    int updateTest(String writer, String text);

    //JPQL 조인
    List<Memo> mtoJoin1();

}
