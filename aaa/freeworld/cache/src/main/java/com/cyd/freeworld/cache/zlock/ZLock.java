package com.cyd.freeworld.cache.zlock;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 锁对象的抽象
 *
 * @author chenyadong
 * @since 2026-04-06
 */
// Lombok注解，自动生成全参构造函数
@AllArgsConstructor
public class ZLock implements AutoCloseable {
    @Getter
    private final Object lock;

    private final LuckLockTemplate locker;

    @Override
    public void close() throws Exception {
        locker.unlock(lock);
    }
}
