
package com.freshlink.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.freshlink.entity.DonationRequest;

public interface DonationRequestRepository extends JpaRepository<DonationRequest, Long> {

}
