package com.example.workflow.delegates;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class OutputScriptTask implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        System.out.println("outPut script : " + execution.getVariable("output"));

        System.out.println("Global variable *********** : " + execution.getVariable("output_gender"));

    }
}
