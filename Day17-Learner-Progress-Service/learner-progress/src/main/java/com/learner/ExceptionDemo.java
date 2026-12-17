package com.learner;

import java.sql.SQLException;

import com.learner.dao.LearnerDao;
import com.learner.entity.Learner;

public class ExceptionDemo {

    public static void main(String[] args) {

        LearnerDao dao = new LearnerDao();

        try {

            Learner learner = dao.findByIdWithRetry(1);

            if (learner != null) {
                System.out.println(learner);
            } else {
                System.out.println("Learner not found.");
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }
    }
}