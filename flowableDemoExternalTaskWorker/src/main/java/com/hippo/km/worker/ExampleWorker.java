package com.hippo.km.worker;

import org.flowable.external.client.AcquiredExternalWorkerJob;
import org.flowable.external.worker.WorkerResult;
import org.flowable.external.worker.WorkerResultBuilder;
import org.flowable.external.worker.annotation.FlowableWorker;
import org.springframework.stereotype.Component;

@Component
public class ExampleWorker {

    @FlowableWorker(topic = "eligible_create_summary")
    public void processJobEligibleCreateSummary(AcquiredExternalWorkerJob job) {
        Object name = job.getVariables().get("name");
        System.out.println("patient : "+name.toString()+" was eligible for Trail");
    }

    @FlowableWorker(topic = "eligible_notify_site")
    public void processJobEligibleNotifySite(AcquiredExternalWorkerJob job) {
        Object name = job.getVariables().get("name");
        System.out.println("Dear site admin please prepare for patient : "+name.toString());
    }

    @FlowableWorker(topic = "not_eligible_status_update")
    public void processJobNotEligibleStatusUpdate(AcquiredExternalWorkerJob job) {
        Object name = job.getVariables().get("name");
        Object reason = job.getVariables().get("reason");
        System.out.println("patient : "+name.toString()+" was not eligible for Trail \n Reason: "+reason.toString());
    }

    @FlowableWorker(topic = "not_eligible_notify_user")
    public void processJobNotEligibleNotifyUser(AcquiredExternalWorkerJob job) {
        Object name = job.getVariables().get("name");
        System.out.println("Dear "+name.toString()+" Unfortunately you are not eligible for Trail. thanks");
    }
    
    @FlowableWorker(topic = "myTopic")
    public WorkerResult processJob(AcquiredExternalWorkerJob job, WorkerResultBuilder resultBuilder) {
        System.out.println("Executed job: " + job.getId());
        Object errorMessage = job.getVariables().get("errorMessage");
        if (errorMessage != null) {
            return resultBuilder.failure()
                    .message(errorMessage.toString())
                    .details("Error message details");
        }
        
        return resultBuilder.success()
                .variable("message", "Job has been executed");
    }

}
