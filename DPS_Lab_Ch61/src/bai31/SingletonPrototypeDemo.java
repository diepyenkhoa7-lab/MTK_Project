package bai31;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.function.Supplier;

public final class SingletonPrototypeDemo {
    private static final int THREAD_COUNT = 100;

    private SingletonPrototypeDemo() {
    }

    public static void main(String[] args) throws Exception {
        checkSingleton("Double-checked locking", GlobalConfigManager::getInstance);
        checkSingleton("Enum", () -> EnumConfigManager.INSTANCE);
        checkMonsterClone();
    }

    private static <T> void checkSingleton(String label, Supplier<T> getInstance) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(THREAD_COUNT);
        Set<T> instances = Collections.synchronizedSet(
                Collections.newSetFromMap(new IdentityHashMap<>()));
        CountDownLatch ready = new CountDownLatch(THREAD_COUNT);
        CountDownLatch start = new CountDownLatch(1);
        List<Future<?>> tasks = new ArrayList<>();

        try {
            for (int i = 0; i < THREAD_COUNT; i++) {
                tasks.add(pool.submit(() -> {
                    ready.countDown();
                    await(start);
                    instances.add(getInstance.get());
                }));
            }

            ready.await();
            start.countDown();

            for (Future<?> task : tasks) {
                task.get();
            }

            if (instances.size() != 1) {
                throw new AssertionError(label + " created " + instances.size() + " instances");
            }

            T onlyInstance = instances.iterator().next();
            System.out.println(label + ": one instance, hashCode=" + onlyInstance.hashCode());
        } finally {
            pool.shutdownNow();
        }
    }

    private static void await(CountDownLatch latch) {
        try {
            latch.await();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Thread was interrupted", exception);
        }
    }

    private static void checkMonsterClone() {
        Monster original = new Monster("Orc", List.of("Slash"));
        Monster copy = original.clone();
        original.learnSkill("Roar");

        if (copy.getSkills().contains("Roar")) {
            throw new AssertionError("The clone shares its skills list with the original");
        }

        System.out.println("Original skills=" + original.getSkills());
        System.out.println("Clone skills=" + copy.getSkills());
    }
}
