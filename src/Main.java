import entities.Lesson;
import entities.Task;
import entities.Video;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner in = new Scanner(System.in);
        List<Lesson> listaLessons = new ArrayList<>();

        System.out.print("Quantas aulas tem o curso?: ");
        int n = in.nextInt();
        in.nextLine();

        for (int i = 1; i <= n; i++) {
            System.out.println("\nDados da " + i + "°  aula:");
            System.out.print("Conteúdo ou tarefa (c/t)? : ");
            char resp = in.next().charAt(0);
            in.nextLine();
            System.out.print("Titulo: ");
            String title = in.nextLine();
            if (resp == 'c') {
                System.out.print("URL do vídeo: ");
                String url = in.nextLine();
                System.out.print("Duração em segundos: ");
                int seconds = in.nextInt();
                in.nextLine();
                listaLessons.add(new Video(title, url, seconds));
            } else if (resp == 't') {
                System.out.print("Descrição: ");
                String description = in.nextLine();
                System.out.print("Quantidade de questões: ");
                int qtdQuestion = in.nextInt();
                in.nextLine();
                listaLessons.add(new Task(title, description, qtdQuestion));
            }
        }

        int sumDuration = 0;
        for (Lesson l: listaLessons) {
            sumDuration += l.duration();
        }

        System.out.println("\nDURAÇÃO TOTAL DO CURSO = " + sumDuration +" segundos");

    }
}