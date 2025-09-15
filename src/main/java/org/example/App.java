package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {

    public void run() {

        System.out.println("Todo App 시작");

        try (Scanner sc = new Scanner(System.in)) {

            List<Todo> todos = new ArrayList<>();
            long todoLastId = 0;

            while (true) {
                System.out.print("명령어 ) ");
                String cmd = sc.nextLine().trim();

                if (cmd.equals("exit")) break;
                else if (cmd.equals("add")) {
                    long id = todoLastId + 1;

                    System.out.print("할 일 : ");
                    String content = sc.nextLine().trim();

                    Todo todo = new Todo(id, content);
                    todos.add(todo);
                    todoLastId++;

                    System.out.printf("%d번 생성됨\n", id);
                }
                else if (cmd.equals("list")) {
                    System.out.println("  번호  /  내용  ");

                    // 원래 배운 코드
//                    for (Todo todo : todos) {
//                        System.out.printf("  %d  /  %s  \n", todo.getId(), todo.getContent());
//                    }

                    // 조금 다른 버전 / new 버전
                    todos.forEach(t -> System.out.printf("  %d  /  %s  \n", t.getId(), t.getContent()));
                }
                else if (cmd.equals("delete")) {
                    System.out.print("삭제할 할 일 번호 : ");

                    long id = Long.parseLong((sc.nextLine().trim()));

                    // 예전 버전
//                    for (int i = 0; i < todos.size(); i++) {
//                        Todo todo = todos.get(i);
//                        if (todo.getId() == id) {
//                            id = i;
//                            todos.remove(i);
//                            break;
//                        }
//                    }
//                    id++;

                    // 비슷하게 다른 버전
                    // 순회 가능한 요소 removeIf 쓰면 알아서 찾는다. (JS에서 많이 쓰는 방식)
                    boolean isRemoved = todos.removeIf(todo -> todo.getId() == id);

                    if (!isRemoved) {
                        System.out.printf("%d번 할 일은 없음.\n", id);
                        continue;
                    }

                    System.out.printf("%d번 할 일이 삭제\n", id);
                }
                else if (cmd.equals("modify")) {
                    System.out.print("수정할 할 일 번호 : ");

                    long id = Long.parseLong((sc.nextLine().trim()));

                    // 기존 버전과 다른 버전
                    Todo foundTodo = todos.stream()
                            .filter(todo -> todo.getId() == id)
                            .findFirst().orElse(null);

                    if (foundTodo == null) {
                        System.out.printf("%d번 할 일은 없음.\n", id);
                        continue;
                    }

                    System.out.printf("기존 할 일 : %s\n", foundTodo.getContent());
                    System.out.print("새 할 일 : ");

                    foundTodo.setContent(sc.nextLine().trim());

                    System.out.printf("%d번 할 일이 수정됨\n", id);
                }
            }
        }

        System.out.println("Todo App 끝");
    }
}
