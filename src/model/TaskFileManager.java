package model;

import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.io.FileReader;
import java.io.BufferedReader;

public class TaskFileManager {

    public static void save(ArrayList<Task> tarefas) throws IOException {

        BufferedWriter writer = new BufferedWriter(new FileWriter("tasks.txt"));
        for (Task tarefa : tarefas) {
            writer.write(tarefa.getId() + ";" + tarefa.getTitulo() + ";" + tarefa.isConcluido());
            writer.newLine();
        }
        writer.close();
    }

    public static ArrayList<Task> load() throws IOException {
        ArrayList<Task> tarefas = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("tasks.txt"));
        String linha;
        while ((linha = reader.readLine()) != null) {
            String[] partes = linha.split(";");
            int id = Integer.parseInt(partes[0]);
            String titulo = partes[1];
            boolean concluido = Boolean.parseBoolean(partes[2]);
            Task tarefa = new Task(id, titulo);
            tarefa.setConcluido(concluido);
            tarefas.add(tarefa);
        }
        reader.close();
        return tarefas;
    }
}
