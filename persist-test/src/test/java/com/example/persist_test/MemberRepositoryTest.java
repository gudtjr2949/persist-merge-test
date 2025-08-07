package com.example.persist_test;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.StopWatch;

@Slf4j
@SpringBootTest
class MemberRepositoryTest {

    @PersistenceContext
    private EntityManager em;

    private final int MEMBER_CNT = 1_000_000;
    private final int BATCH_SIZE = 1000;

    @Test
    @Transactional
    void persist을_사용해_member_엔티티를_저장한다() {
        StopWatch stopWatch = new StopWatch();
        stopWatch.start("persist");

        for (int i = 0 ; i < MEMBER_CNT ; i++) {
            Member member = new Member((long) i, i + "번째 회원", i);
            em.persist(member);

            if ((i + 1) % BATCH_SIZE == 0) {
                em.flush();
                em.clear();
            }
        }

        em.flush();
        em.clear();

        stopWatch.stop();
        log.info(stopWatch.prettyPrint());
    }

    @Test
    @Transactional
    void merge를_사용해_member_엔티티를_저장한다() {
        StopWatch stopWatch = new StopWatch();
        stopWatch.start("merge");

        for (int i = 0 ; i < MEMBER_CNT ; i++) {
            Member member = new Member((long) i,i + "번째 회원", i);
            em.merge(member);

            if ((i + 1) % BATCH_SIZE == 0) {
                em.flush();
                em.clear();
            }
        }

        em.flush();
        em.clear();

        stopWatch.stop();
        log.info(stopWatch.prettyPrint());
    }
}