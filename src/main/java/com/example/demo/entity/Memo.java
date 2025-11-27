package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "MEMO")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Memo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AutoIncrement
    //@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "my_seq") // Sequence 사용
    //@SequenceGenerator(name = "my_seq", sequenceName = "시퀸스명 ") // Sequence를 생성
    private Long id; // <- null 허용
    //private long id; // <- null 비허용
    @Column(nullable = false, length = 200)
    private String writer;
    @Column(columnDefinition = "varchar(200) default 'y'") // 직접 컬럼 관련 설정을 함 -> DB가서 칠거 자바가 알아서 해줌
    private String text;


    // ManyToOne - N:1조인
    @ManyToOne
    @JoinColumn(name = "member_id") //FK로 member_id로 추가함
    private Member member;
}
