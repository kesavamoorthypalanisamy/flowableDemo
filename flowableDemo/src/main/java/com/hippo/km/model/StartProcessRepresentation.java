package com.hippo.km.model;

public record StartProcessRepresentation(String name,String disease,Integer age,
    String stage,Boolean diagnoseConfirmation,String activityLevel,String comorbidities,
    String medicationsPast6m,String biomarkers) {

}
