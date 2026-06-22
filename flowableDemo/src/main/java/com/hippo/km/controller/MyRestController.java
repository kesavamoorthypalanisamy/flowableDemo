package com.hippo.km.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.hippo.km.model.StartProcessRepresentation;
import com.hippo.km.service.MyService;

@RestController
public class MyRestController {

    private final MyService myService;
    

    public MyRestController(MyService myService) {
        this.myService = myService;
    }

   @PostMapping(value="/process")
    public void startProcessInstance(@RequestBody StartProcessRepresentation startProcessRepresentation) {
        myService.startProcess(startProcessRepresentation);
    }

    // @RequestMapping(value="/tasks", method= RequestMethod.GET, produces=MediaType.APPLICATION_JSON_VALUE)
    // public List<TaskRepresentation> getTasks(@RequestParam String assignee) {
    //     List<Task> tasks = myService.getTasks(assignee);
    //     List<TaskRepresentation> dtos = new ArrayList<TaskRepresentation>();
    //     for (Task task : tasks) {
    //         dtos.add(new TaskRepresentation(task.getId(), task.getName()));
    //     }
    //     return dtos;
    // }
}

