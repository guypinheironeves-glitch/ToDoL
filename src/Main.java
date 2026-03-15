import model.TaskManager;

void main() throws InterruptedException {

    Scanner sc = new Scanner(System.in);
    TaskManager manager = new TaskManager();

    boolean onoff = true;

    IO.println("\n Welcome to ToDoL!");
    Thread.sleep(2000);

    while (onoff) {

        IO.println("\n 1 - Add a task \n 2 - List tasks \n 3 - Complete task \n 4 - Remove task \n 5 - List completed tasks \n 6 - Edit task \n 7- Exit ");
        IO.print("\n >> ");

        int option = -1;

        try {
            option = sc.nextInt();
        } catch (Exception e) {
            System.out.println("Invalid option!");
            sc.nextLine();
        }

        int id;

        switch (option) {

            case 1:
                IO.println("\nEnter the task title:");
                Thread.sleep(900);
                IO.print("\n >> ");
                sc.nextLine();
                String titulo = sc.nextLine();
                manager.adicionarTarefa(titulo);
                Thread.sleep(900);
                break;

            case 2:
                manager.listarTarefas();
                Thread.sleep(900);
                break;

            case 3:
                manager.listarTarefas();
                IO.println("\nEnter the task code:");
                IO.print("\n >> ");
                id = sc.nextInt();
                manager.concluirTarefa(id);
                Thread.sleep(3000);
                break;

            case 4:
                manager.listarTarefas();
                IO.println("\nEnter the task code to remove:");
                IO.print("\n >> ");
                id = sc.nextInt();
                manager.removerTarefa(id);
                Thread.sleep(900);
                break;

            case 5:
                manager.listarConcluidas();
                Thread.sleep(3000);
                break;

            case 6:
                manager.listarTarefas();
                IO.println("\nEnter the task code:");
                IO.print("\n >> ");
                id = sc.nextInt();
                IO.println("Enter the new title:");
                IO.print("\n >> ");
                sc.nextLine();
                String novoTitulo = sc.nextLine();
                manager.editarTarefa(id, novoTitulo);
                Thread.sleep(900);
                break;

            case 7:
            case 0:
                IO.println("Goodbye!");
                Thread.sleep(1500);
                onoff = false;
                break;
        }
    }
}
