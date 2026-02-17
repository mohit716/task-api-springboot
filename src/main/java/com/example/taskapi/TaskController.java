package com.example.taskapi;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController{
    private final List<Task> tasks = new ArrayList<>();
    // DTO for POST /tasks request body.
// Client sends JSON like: { "title": "Buy milk" }
//
// Spring does this automatically:
//
//   // (manual thinking)
//   CreateTaskRequest req = new CreateTaskRequest();
//   req.title = "Buy milk";   // value comes from JSON key "title"
//
// After that, inside createTask(), req.title is ready to use.
    public static class CreateTaskRequest{
	public String title;
    }

    @PostMapping
    public Task createTask(@RequestBody CreateTaskRequest req){
	Task t = new Task(req.title);
	tasks.add(t);
	return t;
    }

    @GetMapping
    public List<Task> getAllTasks(){
	return tasks;
    }
}
