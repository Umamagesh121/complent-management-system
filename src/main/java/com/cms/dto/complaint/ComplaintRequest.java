package com.cms.dto.complaint;

import com.cms.enums.ComplaintPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplaintRequest {

     @NotBlank(message = "Complaint title is required")
    @Size(min = 5, max = 150,
            message = "Title must be between 5 and 150 characters")
    private String title;

    @NotBlank(message = "Complaint description is required")
    @Size(min = 10, max = 2000,
            message = "Description must be between 10 and 2000 characters")
    private String description;

    @NotNull(message = "Category is required")
    private Long categoryId;

    @NotNull(message = "Department is required")
    private Long departmentId;

    @NotNull(message = "Priority is required")
    private ComplaintPriority priority;

    private String location;

    private String landmark;
    
}
