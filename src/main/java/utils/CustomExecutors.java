package utils;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class CustomExecutors {

    private CustomExecutors() {
        // 인스턴스 생성 방지
        throw new AssertionError();
    }

    public static ExecutorService newCustomThreadPool(int corePoolSize, int maximumPoolSize, int queueSize) {
        return new ThreadPoolExecutor(
            corePoolSize,
            maximumPoolSize,
            0L, TimeUnit.MILLISECONDS,
            new ArrayBlockingQueue<>(queueSize),// 요청 대기열
            new ThreadPoolExecutor.AbortPolicy()); // 큐 꽉 차면 거절
    }
}
