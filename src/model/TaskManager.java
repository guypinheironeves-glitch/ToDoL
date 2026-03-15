package model;

import java.util.ArrayList;

public class TaskManager {

    private final ArrayList<Task> tarefas = new ArrayList<>();
    private int count = 0;

    public void adicionarTarefa(String titulo) {
        for (Task tarefa : tarefas) {
            if (tarefa.getTitulo().equals(titulo)) {
                System.out.println("Task already exists!");
                return;
            }
        }
        count++;
        Task novaTarefa = new Task(count, titulo);
        tarefas.add(novaTarefa);
        System.out.println("Task added successfully!");
    }

    public void listarTarefas() {

        if (tarefas.isEmpty()) {
            System.out.println("No tasks found!");
            return;
        }

        for (Task tarefa : tarefas) {
            System.out.println(tarefa);
        }
    }

    public void listarConcluidas() {

        if (tarefas.isEmpty()) {
            System.out.println("No tasks found!");
            return;
        }

        boolean found = false;

        for (Task tarefa : tarefas) {
            if (tarefa.isConcluido()) {
                System.out.println(tarefa);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No completed tasks found!");
        }
    }


    public void concluirTarefa(int id) {

        if (tarefas.isEmpty()) {
            System.out.println("No tasks found!");
            return;
        }

        boolean search = false;

        for (Task tarefa : tarefas) {

            if (tarefa.getId() == id) {

                tarefa.setConcluido(true);
                search = true;
            }
        }

        if (search) {
            System.out.println("Task complete!");

        } else {
            System.out.println("Task not found!");
        }
    }

    public void removerTarefa(int id) {
        if (tarefas.isEmpty()) {
            System.out.println("No tasks found!");
            return;
        }
        boolean search = false;
        for (int i = 0; i < tarefas.size(); i++) {
            if (tarefas.get(i).getId() == id) {
                tarefas.remove(i);
                search = true;
            }
        }
        if (search) {
            System.out.println("Task removed successfully!");
        } else {
            System.out.println("Task not found!");
        }
    }

    public void editarTarefa(int id, String titulo) {
        if (tarefas.isEmpty()) {
            System.out.println("No tasks found!");
            return;
        }
        boolean search = false;
        for (Task tarefa : tarefas) {
            if (tarefa.getId() == id) {
                tarefa.setTitulo(titulo);
                search = true;
            }
        }
        if (search) {
            System.out.println("Task edited successfully!");
        } else {
            System.out.println("Task not found!");
        }
    }
}