package com.example.workflow.otherBpmn.listeners;

import org.camunda.bpm.engine.delegate.DelegateTask;
import org.camunda.bpm.engine.delegate.TaskListener;

public class ConfirmAgeTaskListener implements TaskListener {
    @Override
    public void notify(DelegateTask delegateTask) {
        Integer currentAge = Integer.valueOf(delegateTask.getVariable("age").toString());
        Integer newAge = currentAge + 1; // Example: increment age
        delegateTask.setVariable("newAge", String.valueOf(newAge));

    }
}
