package com.example.workflow.delegates;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;

public class MessageEndAndSendTask implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String businessKey = execution.getProcessBusinessKey();

        String question = (String) execution.getVariable("question");
        System.out.println("Sending message from delegate for businessKey: " + businessKey);

        execution.getProcessEngineServices().getRuntimeService()
                .createMessageCorrelation("endEvent") // message name in BPMN
                .processInstanceBusinessKey(businessKey)       // correlate to waiting process
                .setVariable("question", question)       // optional process vars
                .correlate(); // sends the message
    }
}
