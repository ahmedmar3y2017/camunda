package com.example.workflow.delegates;

import com.example.workflow.pojo.CustomerData;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.Expression;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.camunda.bpm.model.bpmn.instance.camunda.CamundaProperties;
import org.springframework.stereotype.Component;
import org.camunda.spin.Spin;
import org.camunda.spin.json.SpinJsonNode;
import static org.camunda.spin.Spin.JSON;

@Component
public class ServiceTask implements JavaDelegate {

    private Expression url;


    @Override
    public void execute(DelegateExecution execution) throws Exception {


        System.out.println("ServiceTask .... ");

        // get field injection
        System.out.println("Expression is : " + url.getValue(execution));

        System.out.println("Camunda Extension Properties");
        // get extension properties
        org.camunda.bpm.model.bpmn.instance.ServiceTask serviceTask = (org.camunda.bpm.model.bpmn.instance.ServiceTask) execution.getBpmnModelElementInstance();

        CamundaProperties camundaProperties = serviceTask.getExtensionElements().getElementsQuery().filterByType(CamundaProperties.class)
                .singleResult();
        camundaProperties.getCamundaProperties().stream().
                forEach(camundaProperty -> {
                    System.out.println(" camunda key : " + camundaProperty.getCamundaName());
                    System.out.println(" camunda value : " + camundaProperty.getCamundaValue());

                });

        // create custom onject as a variable
        CustomerData data = new CustomerData();
        data.setName("Alice");
        data.setAge(29);

        CustomerData.Address address = new CustomerData.Address();
        address.setCity("Sydney");
        address.setCountry("Australia");
        data.setAddress(address);

        // Convert POJO → JSON → store
        execution.setVariable("customerData", JSON(data));


    }
}
