package com.example.demo.repository;

import com.example.demo.entity.Memo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class MemoCustomRepositoryImpl implements MemoCustomRepository {

    // Entity Manager - Object that can access Persistence Property
    // 엔티티 매니저 - 영속성 영역에 접근 가능한 객체
    @PersistenceContext
    private EntityManager em;


    @Override
    public int updateTest(String writer, String text) {

        // 자바 관련 프로그램 코드 작성...
        //JPQL
        String sql = "update Memo m set m.text = :a where m.writer = :b";

        // 쿼리 생성
        Query query = em.createQuery(sql); //javax 타입
        query.setParameter("a", text); //파라미터 저장
        query.setParameter("b", writer); //파라미터 저장
        
        // insert, update, delete 는 executeUpdate 문을 사용함
        // select getREsultList, getSingleResult를 사용함
        int result = query.executeUpdate(); //insert, delete는 execueteUpdate()

        return result;
    }

    @Override
    public List<Memo> mtoJoin1() {
        String sql = "select m from Memo m inner join m.member";
        //실행결과는 Query 또는 TypeQuery로 받을 수 있음

        TypedQuery<Memo> query = em.createQuery(sql,Memo.class);
        //결과가 한향이라면, getSingleResult로 받음
        List<Memo> list = query.getResultList();

        return list;
    }

}
