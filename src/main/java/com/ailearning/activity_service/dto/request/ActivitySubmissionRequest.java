
package com.ailearning.activity_service.dto.request;

import com.ailearning.activity_service.dto.response.ActivityGenerationResponse;
import com.ailearning.activity_service.enums.ActivitySource;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActivitySubmissionRequest {

    private Long activityId;

    private Long studentId;

    private ActivitySource source;

    private ActivityGenerationResponse generatedActivity;

    private List<AnswerRequest> answers;
}
