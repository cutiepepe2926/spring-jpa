package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Entity // JPA가 이 클래스를 entity로 관리함
@Table(name="MEMBER") // 테이블 명
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@EntityListeners(AuditingEntityListener.class) // 자동 생성 허용
public class Member {

    @Id // PK 지정
    private String id;
    @Column(nullable = false, length = 50) // VARCHAR = 50;
    private String name;
    @CreatedDate // JPA에 INSERT 시에 날짜를 자동 입력 (설정 필요)
    @Column(nullable = false)
    private LocalDateTime sighDate;

}
