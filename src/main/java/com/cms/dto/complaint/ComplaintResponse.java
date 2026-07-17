package com.cms.dto.complaint;

import com.cms.enums.ComplaintPriority;
import com.cms.enums.ComplaintStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplaintResponse {

    private Long id;

    private String complaintNumber;

    private String title;

    private String description;

    private String category;

    private String department;

    private ComplaintPriority priority;

    private ComplaintStatus status;

    private Long userId;

    private String userName;

    private Long assignedStaffId;

    private String assignedStaffName;

    private String remarks;

    private String location;

    private String landmark;

    private Integer attachmentCount;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
