package com.hippo.km.service;

import java.util.HashMap;
import java.util.Map;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.runtime.ProcessInstance;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.hippo.km.model.StartProcessRepresentation;

@Service
@Transactional
public class MyService {

    private final RuntimeService runtimeService;
    

    public MyService(RuntimeService runtimeService) {
        this.runtimeService = runtimeService;
    }


    @Transactional
    public void startProcess(StartProcessRepresentation processRepresentation) {

        Map<String, Object> variables = new HashMap<String, Object>();
        variables.put("name", processRepresentation.name());
        variables.put("disease", processRepresentation.disease());
        variables.put("age", processRepresentation.age());
        variables.put("stage", processRepresentation.stage());
        variables.put("diagnoseConfirmation", processRepresentation.diagnoseConfirmation());
        variables.put("activityLevel", processRepresentation.activityLevel());
        variables.put("comorbidities", processRepresentation.comorbidities());
        variables.put("medicationsPast6m", processRepresentation.medicationsPast6m());
        variables.put("biomarkers", processRepresentation.biomarkers());

        ProcessInstance process = runtimeService.startProcessInstanceByKey("patientPrescreening", variables);
        
    }


}
