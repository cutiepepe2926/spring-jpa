package com.example.demo.jpa;

import com.example.demo.entity.Memo;
import com.example.demo.repository.MemoRepository;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@SpringBootTest
public class JPAQueryMethod02 {
    @Autowired
    MemoRepository memoRepository;

//    @Test
//    public void testCode01() {
//        //List<Memo> list = memoRepository.findByIdBetween(10L,20L);
//        //List<Memo> list = memoRepository.findByTextLike("%1");
//        //List<Memo> list = memoRepository.findByTextLikeOrderByIdDesc("%1%");
////        List<String> writers = new ArrayList<>();
////        writers.add("admin");
////        writers.add("admin29");
////        writers.add("업데이트");
////        List<Memo> list = memoRepository.findByWriterIn(writers);
//        //List<Memo> list = memoRepository.findByTextLikeOrWriterLike("%12%","%13%");
////        Pageable pageable = PageRequest.of(0, 10);
////        Page<Memo> list = memoRepository.findByTextLikeAndWriterLike("%1%", "%2%", pageable );
////        System.out.println(list.getSize());
////        System.out.println(list.getContent().toString());
//    }

//    @Test
//    public void testCode02() {
//        //List<Memo> memos = memoRepository.getListDesc();
//        //List<Memo> memos = memoRepository.getListLike("10");
//        //List<Object[]> memos = memoRepository.getListAsc();
//
//        //System.out.println(memos.toString());
//        //System.out.println(memos);
//        Memo memo = Memo.builder().id(5L).writer("업데이트").text("업데이트").build();
//
//        int result = memoRepository.updateMemo(memo);
//        System.out.println(result);
//    }

//    @Test
//    public void testCode03() {
//
//        Pageable pageable = PageRequest.of(0, 10);
//
//        Page<Memo> page = memoRepository.getListJpa(5L, pageable);
//
//        System.out.println(page.getTotalElements());
//        System.out.println(page.getContent().toString());
//    }

    @Test
    public void testCode04() {
        List<Memo> memoList = memoRepository.getNativeQuery(5L);
        System.out.println(memoList.toString());
    }

}
