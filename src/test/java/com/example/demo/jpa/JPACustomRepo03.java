package com.example.demo.jpa;

import com.example.demo.entity.Memo;
import com.example.demo.repository.MemoCustomRepository;
import com.example.demo.repository.MemoRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class JPACustomRepo03 {
    @Autowired
    private MemoRepository mr;

//    @Test
//    public void test(){
//        int result = mr.updateTest("admin9", "업데이트한값");
//        System.out.println(result);
//    }

    @Test
    public void test02() {
        List<Memo> list = mr.mtoJoin1();
        System.out.println(list.toString());
    }

}
