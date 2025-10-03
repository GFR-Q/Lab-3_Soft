package world.globalcargo.lab3.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import world.globalcargo.lab3.Task;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Controller
public class TaskController {

    private final List<Task> tasks = new ArrayList<>();
    private Long nextId = 1L;

    public TaskController() {
        tasks.add(new Task(nextId++, "Завершить проектное предложение", "2025-10-15", false));
        tasks.add(new Task(nextId++, "Проверить отправленный код", "2025-10-12", true));
    }

    @GetMapping("/tasks")
    public String index(Model model) {
        model.addAttribute("tasks", tasks);
        return "tasks/index";
    }

    @GetMapping("/tasks/add")
    public String showAddTaskForm() {
        return "tasks/add";
    }


    @PostMapping("/tasks/add")
    public String addTask(@RequestParam String name, @RequestParam String deadlineDate,Model model) {
        Task task = new Task(nextId++, name, deadlineDate, false);
        tasks.add(task);
        model.addAttribute("tasks", tasks);
        return "tasks/index";
    }

    @GetMapping("/tasks/details/{id}")
    public String taskDetails(@PathVariable Long id, Model model) {
        findTaskById(id).ifPresent(task -> model.addAttribute("task", task));
        return "tasks/details";
    }

    @GetMapping("/tasks/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        findTaskById(id).ifPresent(task -> model.addAttribute("task", task));
        return "tasks/edit";
    }

    @PostMapping("/tasks/edit")
    public String editTask(@RequestParam Long id,
                           @RequestParam String name,
                           @RequestParam String deadlineDate,
                           @RequestParam(required = false) Boolean isCompleted,Model model) {
        findTaskById(id).ifPresent(task -> {
            task.setName(name);
            task.setDeadlineDate(deadlineDate);

            task.setCompleted(isCompleted != null && isCompleted);
        });
        model.addAttribute("task", findTaskById(id).orElse(null));
        return "tasks/details";     }

    @PostMapping("/tasks/delete/{id}")
    public String deleteTask(@PathVariable Long id,Model model) {
        tasks.removeIf(task -> Objects.equals(task.getId(), id));
        model.addAttribute("tasks", tasks);
        return "tasks/index";     }

    private Optional<Task> findTaskById(Long id) {
        return tasks.stream()
                .filter(t -> Objects.equals(t.getId(), id))
                .findFirst();
    }
}