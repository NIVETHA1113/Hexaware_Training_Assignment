package com.learner.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLTransientException;
import java.util.ArrayList;
import java.util.List;

import com.learner.entity.Learner;
import com.learner.entity.LearnerProgress;  
import com.learner.util.ConnectionFactory;


public class LearnerDao {
// creating a new learner
    public void create(Learner learner) throws SQLException {

        String sql = "INSERT INTO learner VALUES (?, ?, ?, ?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, learner.getLearnerId());
            ps.setString(2, learner.getName());
            ps.setString(3, learner.getCourse());
            ps.setInt(4, learner.getProgress());

            ps.executeUpdate();

            System.out.println("Learner added successfully!");
        }
        
    }

    // finding the learner by id
    public Learner findById(int id) throws SQLException {

    String sql = "SELECT * FROM learner WHERE learner_id = ?";

    try (Connection con = ConnectionFactory.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return new Learner(
                    rs.getInt("learner_id"),
                    rs.getString("name"),
                    rs.getString("course"),
                    rs.getInt("progress")
                );
            }
        }
    }

    return null;
}

// display all the learners
public List<Learner> findAll() throws SQLException {

    String sql = "SELECT * FROM learner";

    List<Learner> learners = new ArrayList<>();

    try (Connection con = ConnectionFactory.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            learners.add(new Learner(
                rs.getInt("learner_id"),
                rs.getString("name"),
                rs.getString("course"),
                rs.getInt("progress")
            ));
        }
    }

    return learners;
}

// update the learners
public void update(int id, int progress) throws SQLException {

    String sql = "UPDATE learner SET progress = ? WHERE learner_id = ?";

    try (Connection con = ConnectionFactory.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, progress);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Progress updated successfully!");
        } else {
            System.out.println("Learner not found!");
        }
    }
}

// delete a learner
public void delete(int id) throws SQLException {

    String sql = "DELETE FROM learner WHERE learner_id = ?";

    try (Connection con = ConnectionFactory.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Learner deleted successfully!");
        } else {
            System.out.println("Learner not found!");
        }
    }
}

public List<LearnerProgress> readProgress() throws SQLException {

    String sql = "SELECT * FROM vw_learner_progress";

    List<LearnerProgress> list = new ArrayList<>();

    try (Connection con = ConnectionFactory.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            list.add(new LearnerProgress(
                rs.getInt("learner_id"),
                rs.getString("name"),
                rs.getString("course"),
                rs.getInt("progress")
            ));
        }
    }

    return list;
}
public void batchUpdate() throws SQLException {

    String sql = "UPDATE learner SET progress = ? WHERE learner_id = ?";

    try (Connection con = ConnectionFactory.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        long start = System.nanoTime();

        for (int i = 101; i <= 600; i++) {

            ps.setInt(1, 80);
            ps.setInt(2, i);

            ps.addBatch();
        }

        ps.executeBatch();

        long end = System.nanoTime();

        System.out.println("500 batch updates executed.");
        System.out.println("Time taken: " +
                           (end - start) / 1000000.0 + " ms");
    }
}

public Learner findByIdWithRetry(int id) throws SQLException {

    String sql = "SELECT * FROM learner WHERE learner_id = ?";

    for (int attempt = 1; attempt <= 3; attempt++) {

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setQueryTimeout(5);
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Learner(
                        rs.getInt("learner_id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getInt("progress")
                    );
                }

                return null;
            }

        } catch (SQLTransientException e) {

            System.out.println("Temporary database error.");
            System.out.println("Attempt " + attempt + " failed.");

            if (attempt == 3) {
                throw new SQLException("Maximum retry attempts reached.");
            }

            System.out.println("Retrying...");

        } catch (SQLException e) {

            throw new SQLException("Unable to retrieve learner.");
        }
    }

    return null;
}
}
