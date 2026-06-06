package com.ems.dto;

import lombok.Data;

@Data
public class TeachingPlanConfigDTO {
    private Long planId;
    private java.util.List<RuleConfigDTO> rules;
}

@Data
class RuleConfigDTO {
    private String ruleType;
    private String ruleValue;
}
