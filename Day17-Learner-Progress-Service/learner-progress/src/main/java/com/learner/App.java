package com.learner;

import java.sql.SQLException;
import com.learner.dao.LearnerDao;
import com.learner.entity.Learner;

public class App {

    public static void main(String[] args) {

        LearnerDao dao = new LearnerDao();

        try {

            System.out.println("\nAll Learners:");
            dao.findAll().forEach(l -> System.out.println(l));

            System.out.println("\nSearch Learner:");
            System.out.println(dao.findById(1));

            System.out.println("\nUpdate Progress:");
            dao.update(1, 95);

            System.out.println("\nDelete Learner:");
            dao.delete(6);

            System.out.println("\nUpdated Learner List:");
            dao.findAll().forEach(l -> System.out.println(l));

        } catch (SQLException e) {

            System.out.println("Database operation failed.");
        }
    }
}