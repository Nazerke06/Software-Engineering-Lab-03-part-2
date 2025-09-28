package com.example.demo.controllers;

import com.example.demo.models.Task;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private List<Task> tasks = new ArrayList<>();
    private Long counter = 1L;

    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", tasks);
        return "tasks/list";
    }

    @GetMapping("/new")
    public String newTaskForm(Model model) {
        model.addAttribute("task", new Task());
        return "tasks/new";
    }

    @PostMapping
    public String createTask(@ModelAttribute Task task) {
        task.setId(counter++);
        tasks.add(task);
        return "redirect:/tasks";
    }

    @GetMapping("/{id}")
    public String taskDetails(@PathVariable Long id, Model model) {
        Task task = tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
        model.addAttribute("task", task);
        return "tasks/details";
    }

    @GetMapping("/{id}/edit")
    public String editTaskForm(@PathVariable Long id, Model model) {
        Task task = tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
        model.addAttribute("task", task);
        return "tasks/edit";
    }

    @PostMapping("/{id}/update")
    public String updateTask(@PathVariable Long id, @ModelAttribute Task updatedTask) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                task.setName(updatedTask.getName());
                task.setDeadlineDate(updatedTask.getDeadlineDate());
                task.setCompleted(updatedTask.isCompleted());
            }
        }
        return "redirect:/tasks";
    }

    @PostMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id) {
        tasks.removeIf(task -> task.getId().equals(id));
        return "redirect:/tasks";
    }
}
