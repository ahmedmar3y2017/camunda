package com.example.workflow.delegates;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class SendTask implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        Object age = execution.getVariable("age");
        System.out.println("Sending task ... " + String.valueOf(age));
/*        Object newAge = execution.getVariable("newAge");

        if (newAge!= null )
        System.out.println("Sending task new Age from child ... " + String.valueOf(newAge));
*/

        System.out.println("Local Variable ***********: " + execution.getVariable("local_gender"));
    }
}
