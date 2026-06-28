package com.hms_backend.hms_backend.repository;

import com.hospital.hms.entity.Bed;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface BedRepository extends JpaRepository<Bed, Long> {

    List<Bed> findByStatus(String status);

    List<Bed> findByWard_WardId(Long wardId);

    // Lab Query 7: Available beds per ward
    @Query(value = """
        SELECT w.ward_name, w.ward_type,
               COUNT(b.bed_id) FILTER (WHERE b.status = 'Available') AS available,
               COUNT(b.bed_id) FILTER (WHERE b.status = 'Occupied')  AS occupied,
               w.total_beds
        FROM ward w
        LEFT JOIN bed b ON w.ward_id = b.ward_id
        GROUP BY w.ward_id, w.ward_name, w.ward_type, w.total_beds
        """, nativeQuery = true)
    List<Object[]> getBedSummaryPerWard();
}