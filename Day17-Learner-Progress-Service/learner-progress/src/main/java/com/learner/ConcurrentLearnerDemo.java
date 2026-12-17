
package com.learner;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import com.learner.dao.LearnerDao;
import com.learner.entity.Learner;

public class ConcurrentLearnerDemo {

    public static void main(String[] args) {

        LearnerDao dao = new LearnerDao();

        // It manages a pool of five worker threads. 
        // Instead of manually creating 50 threads, we submit 50 tasks to these five reusable threads.
        ExecutorService executor = Executors.newFixedThreadPool(5);

        List<Future<Learner>> results = new ArrayList<>();

        try {

            for (int i = 101; i <= 150; i++) {

                int id = i;

                // Callable represents a task that can return a value and throw checked exceptions.
                Callable<Learner> task = () -> dao.findById(id);

                // A Future represents the result of a task that may not have completed yet.
                Future<Learner> future = executor.submit(task);

                results.add(future);
            }

            for (Future<Learner> future : results) {

                System.out.println(future.get());
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        } catch (ExecutionException e) {

            System.out.println("Unable to retrieve learner.");

        } finally {

            executor.shutdown();
            // It stops the executor from accepting new tasks and allows previously submitted tasks to finish.
        }
    }
}