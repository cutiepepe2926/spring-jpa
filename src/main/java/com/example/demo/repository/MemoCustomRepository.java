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
    List<Memo> mtoJoin1(); //조인
    List<Object[]> mtoJoin2(long id); //두개 이상의 엔티티 받기
    List<Object[]> mtoJoin3(String name);
    //List<Memo> mtoJoin4(String name); //페치
    
    //쿼리DSL
    //Memo dslSelect(); //기본 구문

}
