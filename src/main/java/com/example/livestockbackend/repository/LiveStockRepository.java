package com.example.livestockbackend.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class LiveStockRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // 🔹 GET ALL LIVESTOCK
    public List<Map<String, Object>> getAllLiveStock() {
        String sql = "SELECT * FROM live_stock";
        return jdbcTemplate.queryForList(sql);
    }

    // 🔹 SAVE LIVESTOCK (ADD)
    public void saveLiveStock(
            String cattleId,
            String type,
            String image,
            String breed,
            String gender,
            String age
    ) {
        String sql = """
            INSERT INTO live_stock
            (cattle_unique_id, cattle_type, cattle_image, breed, gender, age)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        jdbcTemplate.update(
                sql,
                cattleId,
                type,
                image,
                breed,
                gender,
                age
        );
    }

    // 🔹 DELETE LIVESTOCK
    public void deleteById(int id) {
        String sql = "DELETE FROM live_stock WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
