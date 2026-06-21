package com.hippo.km.delegates;

import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.delegate.ExecutionListener;
import org.springframework.stereotype.Component;

@Component
public class LoanProcessCompleteDelegate implements ExecutionListener {

    @Override
    public void notify(DelegateExecution execution) {
        String message = (String) execution.getVariable("message");
        System.out.println(message);
    }

}
