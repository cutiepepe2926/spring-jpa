package com.example.demo.jpa;

import com.example.demo.entity.Memo;
import com.example.demo.repository.MemoCustomRepository;
import com.example.demo.repository.MemoRepository;
import java.util.Arrays;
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

//    @Test
//    public void test02() {
//        List<Memo> list = mr.mtoJoin1();
//        System.out.println(list.toString());
//    }

//    @Test
//    public void test03() {
//        List<Object[]> list = mr.mtoJoin2(1L);
//        for (Object[] obj : list) {
//            System.out.println(Arrays.toString(obj));
//        }
//        System.out.println(list.toString());
//    }

    @Test
    public void test04() {
        List<Object[]> list = mr.mtoJoin3("admin5");
        for (Object[] obj : list) {
            System.out.println(Arrays.toString(obj));
        }
        System.out.println(list.toString());
    }

}
