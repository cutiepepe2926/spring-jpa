package com.example.demo.repository;

import com.example.demo.entity.Memo;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.query.Param;
import org.w3c.dom.stylesheets.LinkStyle;

// JPARepository<엔티티, 엔티티타입>
public interface MemoRepository
        extends JpaRepository<Memo, Long>, MemoCustomRepository, QuerydslPredicateExecutor<Memo> {
        // 커스텀 레포지토리도 상속해줘야 함.
    //쿼리DLS 추가 사용 명시 

    //  쿼리메서드 - 메서드 이름을 보고 JPA가 SQL을 실행시킴
    List<Memo> findByIdBetween(Long start, Long end);

    List<Memo> findByTextLike(String text);
    List<Memo> findByTextLikeOrderByIdDesc(String text);

    //SELECT * FROM MEMO WHERE WRITER in ('10','20','30')
    List<Memo> findByWriterIn(List<String> writers);
    //SELECT * FROM MEMO WHERE TEXT LIKE '%12%' OR WRITER LIKE '%13%'
    List<Memo> findByTextLikeOrWriterLike(String text, String writer);

    // 쿼리메서드의 맨 마지막 매개변수에 Pageable 객체를 전달하면 페이지 처리를 해줌
    // data.domain 패키지임
    Page<Memo> findByTextLikeAndWriterLike(String text, String writer, Pageable pageable);

    /// /////////////////////////////////////////////////////////
    // JPQL - sql과 유사하나 엔티티를 사용해서 sql문을 작성함

    //중요!!!!!!! update 및 delete 구문은 @Modifying, @Transactional을 반드시 사용

    // select, update, delete를 사용할 수 있고, insert는 없음
    // 테이블 명이 아니라 엔티티 명을 적어야 함 (중요)
    @Query("select m from Memo m order by m.id desc")
    List<Memo> getListDesc(); // 메서드 명은 자유

    // 파라미터의 전달  (:변수명)
    @Query("select m from Memo m where m.writer like %:search% order by m.id desc")
    List<Memo> getListLike(@Param("search") String search);

    // select 절을 선택적으로 지정하려면 반환을 object[]로 지정 (여러행인 경우)
    // 단일행은 object로 처리
    @Query("select m.id, m.writer from Memo m order by m.writer asc")
    List<Object[]> getListAsc();

    // JPQL update - 객체파라미터
    // 반환형은 void, int, boolean 다 가능
    //중요!!!!!!! update 및 delete 구문은 @Modifying, @Transactional을 반드시 사용

    @Transactional
    @Modifying
    @Query("update Memo m set m.writer = :#{#a.writer}, m.text = :#{#a.text} where m.id = :#{#a.id}")
    int updateMemo(@Param("a") Memo memo);

    // 마지막 매개변수에 Pageable을 넣어주면 페이지 처리
    @Query("select m from Memo m where m.id > :id")
    Page<Memo> getListJpa(@Param("id") Long id, Pageable pageable);

    /// ////////////////////////////////////////////
    // 네이티브 쿼리
    // JPQL 구문으로 도저히 해결이 안되는 경우, sql문으로 작성이 가능함.
    @Query(value = "select * from memo where id > ? order by id desc",
    nativeQuery = true)
    List<Memo> getNativeQuery(Long id);

    //JPQL조인 -> 커스텀 레파지토리로 옮겨도 상관없음
//    @Query("select m from Memo m inner join m.member")
//    List<Memo> mtoJoin1();




}
