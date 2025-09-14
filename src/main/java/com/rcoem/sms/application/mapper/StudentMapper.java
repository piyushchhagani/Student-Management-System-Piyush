package com.rcoem.sms.application.mapper;

import com.rcoem.sms.application.dto.StudentDetails;
import com.rcoem.sms.domain.entities.StudentInfo;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {
    public StudentDetails toDto(StudentInfo studentInfo) {
        StudentDetails dto = new StudentDetails();
        dto.setId(studentInfo.getId());
        dto.setRollNo(studentInfo.getRollNo());
        dto.setName(studentInfo.getName());
        dto.setEmail(studentInfo.getEmail());
        dto.setDepartment(studentInfo.getDepartment());
        dto.setGender(studentInfo.getGender());
        dto.setCourse(studentInfo.getCourse());
        dto.setMobileNumber(studentInfo.getMobileNumber());
        dto.setDateOfBirth(studentInfo.getDateOfBirth());
        return dto;
    }
    
    public StudentInfo toEntity(StudentDetails studentDetails) {
        StudentInfo entity = new StudentInfo();
        entity.setId(studentDetails.getId());
        entity.setRollNo(studentDetails.getRollNo());
        entity.setName(studentDetails.getName());
        entity.setEmail(studentDetails.getEmail());
        entity.setDepartment(studentDetails.getDepartment());
        entity.setGender(studentDetails.getGender());
        entity.setCourse(studentDetails.getCourse());
        entity.setMobileNumber(studentDetails.getMobileNumber());
        entity.setDateOfBirth(studentDetails.getDateOfBirth());
        return entity;
    }
}
