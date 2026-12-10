package com.campuscare.mapper;

import com.campuscare.dto.CollegeRequest;
import com.campuscare.dto.CollegeResponse;
import com.campuscare.entity.College;

public class CollegeMapper {
    private CollegeMapper() {
        // Prevent object creation
    }

    // Convert CollegeRequest to College Entity
    public static College toEntity(CollegeRequest request) {

        College college = new College();

        college.setName(request.name());
        college.setCode(request.code());
        college.setEmailDomain(request.emailDomain());

        return college;
    }

    // Convert College Entity to CollegeResponse
    public static CollegeResponse toResponse(College college) {

        return new CollegeResponse(
                college.getId(),
                college.getName(),
                college.getCode(),
                college.getEmailDomain(),
                college.isActive(),
                college.getCreatedAt(),
                college.getUpdatedAt()
        );
    }
 }
