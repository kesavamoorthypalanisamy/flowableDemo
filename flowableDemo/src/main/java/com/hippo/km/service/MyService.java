package com.hippo.km.service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.TaskService;
import org.flowable.task.api.Task;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.hippo.km.entity.Person;
import com.hippo.km.repository.PersonRepository;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class MyService {

    private final RuntimeService runtimeService;

    private final TaskService taskService;

    private final PersonRepository personRepository;
    

    @Transactional
    public void startProcess(String assignee) {
        Person person = personRepository.findByUsername(assignee);

        Map<String, Object> variables = new HashMap<String, Object>();
        variables.put("person", person);
        runtimeService.startProcessInstanceByKey("loanApplication", variables);
    }

    @Transactional
    public List<Task> getTasks(String assignee) {
        Person person = personRepository.findByUsername(assignee);
        return taskService.createTaskQuery().taskAssignee(person.getId().toString()).list();
    }

    public void createDemoUsers() {
        if (personRepository.findAll().size() == 0) {
            personRepository.save(new Person("jbarrez", "Joram", "Barrez", new Date()));
            personRepository.save(new Person("trademakers", "Tijs", "Rademakers", new Date()));
        }
    }

}
