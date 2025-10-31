package com.example.workflow.delegates;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;

public class MessageTask implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String processInstanceId = execution.getProcessInstanceId();
        String activityName = execution.getCurrentActivityName();
        Object myVar = execution.getVariable("question");

        System.out.println("=== DemoDelegate ===");
        System.out.println("ProcessInstanceId: " + processInstanceId);
        System.out.println("ActivityName: " + activityName);
        System.out.println("Variable myVar: " + myVar);
        System.out.println("====================");

    }
}
