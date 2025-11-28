package com.example.demo.repository;

import com.example.demo.entity.Memo;
import com.example.demo.entity.QMemo;
import com.querydsl.jpa.impl.JPAQueryFactory;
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

    //쿼리 DSL을 사용하기 위한 팩토리
    private JPAQueryFactory jqf;

    // 생성자 지정
    public MemoCustomRepositoryImpl(EntityManager em) {
        this.jqf = new JPAQueryFactory(em);
    }


    public Memo dslSelet() {

        QMemo memo = QMemo.memo; //QueryDSL을 자바 sql문을 쓰기 위한 클래스

        jqf.selectFrom(memo);

        return null;
    }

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

    // 두 개 이상의 엔티티를 선택적으로 가지고 나올 때 Object[] 타입으로 처리
    @Override
    public List<Object[]> mtoJoin2(long id) {

        String sql = "select m, x from Memo m inner join m.member x where m.id = :id";

        TypedQuery<Object[]> query = em.createQuery(sql,Object[].class);
        query.setParameter("id", id);

        List<Object[]> r = query.getResultList(); // 한 행에 대한 조회

        return r;
    }

    @Override
    public List<Object[]> mtoJoin3(String name) {

        TypedQuery<Object[]> result = em.createQuery(
                "SELECT m, x FROM Memo m JOIN Member x ON m.writer = x.name "
                        + "where x.name = :name"
                , Object[].class);

        result.setParameter("name", name);

        return result.getResultList();
    }
}
