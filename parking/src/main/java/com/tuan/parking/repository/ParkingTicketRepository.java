package com.tuan.parking.repository;

import com.tuan.parking.model.ParkingTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {

    /**
     * Tìm vé gần nhất của một xe mà chưa có check-out time.
     * Sắp xếp theo checkInTime giảm dần để lấy vé mới nhất.
     */
    @Query("SELECT t FROM ParkingTicket t WHERE t.vehicle.id = :vehicleId AND t.checkOutTime IS NULL ORDER BY t.checkInTime DESC")
    Optional<ParkingTicket> findLatestByVehicleIdAndCheckOutIsNull(@Param("vehicleId") Long vehicleId);
}