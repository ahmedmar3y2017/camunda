package com.example.workflow.listeners;

import com.example.workflow.pojo.CustomerData;
import org.camunda.bpm.engine.delegate.DelegateTask;
import org.camunda.bpm.engine.delegate.TaskListener;
import org.camunda.spin.json.SpinJsonNode;
import org.springframework.stereotype.Component;

@Component
public class SampleTaskListener implements TaskListener {
    @Override
    public void notify(DelegateTask delegateTask) {
        System.out.println("Execution Task Listener : !!!!");

        SpinJsonNode json = (SpinJsonNode) delegateTask.getVariable("customerData");

        // Option 1: access fields directly
        String name = json.prop("name").stringValue();
        String city = json.prop("address").prop("city").stringValue();

        // Option 2: map to POJO
        CustomerData data = json.mapTo(CustomerData.class);

        System.out.println("Processing customer: " + data.getName() +
                " from " + data.getAddress().getCity());


    }
}
