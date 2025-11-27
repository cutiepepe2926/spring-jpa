package com.example.demo.jpa;

import com.example.demo.entity.Memo;
import com.example.demo.repository.MemoRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@SpringBootTest
public class JPABasic01 {

    @Autowired
    MemoRepository memoRepository;

//    @Test
//    public void testCode01() {
//
//        for (int i=1; i<30; i++) {
//            Memo memo = Memo.builder().writer("admin"+i).text("test"+i).build();
//            memoRepository.save(memo);
//        }
//
//    }
//
//    @Test
//    public void testCode02() {
//        Optional<Memo> memo = memoRepository.findById(10L);
//
//        if (memo.isPresent()) { // 값이 있다면 true
//            Memo result = memo.get();
//            System.out.println(result.toString());
//        }
//    }

//    @Test
//    public void testCode03() {
//        List<Memo> list = memoRepository.findAll();
//        System.out.println(list.toString());
//    }

//    @Test
//    public void testCode04() {
//        // 20번을 업데이트 - 내부적으로 select 수행 후에 값이 있따면 update 없으면 새로 insert 진행
//        Memo memo = Memo.builder().id(20L).writer("업데이트").text("업데이트").build();
//        Memo reuslt = memoRepository.save(memo);
//        System.out.println("업데이트 된 결과 : " +reuslt.toString());
//    }
    
//    @Test
//    public void testCode05() {
//        memoRepository.deleteById(21L); //21번 삭제
//        // select를 통해서 해당 컬럼이 존재하는 지 확인 후 삭제 진행
//        // 마찬가지로 select 한번 시도 후 없으면 삭제 시도안함
//    }

    //페이지 클래스
    @Test
    public void testCode03() {

        PageRequest pageable = PageRequest.of(0, 10, Sort.by("id").descending() ); //페이지번호, 데이터개수, 정렬조건

        Page<Memo> result = memoRepository.findAll(pageable); //pageRequest를 넣으면 Page타입으로 반환
        for(Memo m : result.getContent() ) {
            System.out.println(m.toString());
        }

        System.out.println("총 페이지수:" + result.getTotalPages());
        System.out.println("총 데이터의수:" + result.getTotalElements());
        System.out.println("현재 페이지의수:" + result.getNumber());
        System.out.println("데이터의 존재여부:" + result.hasContent() );
        System.out.println("시작페이지:" + result.isFirst());
        System.out.println("마지막페이지:" + result.isLast());
        System.out.println("데이터의 개수:" + result.getSize());

    }
}
