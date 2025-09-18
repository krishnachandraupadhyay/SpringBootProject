package com.todoapplication.todoapplication.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.todoapplication.todoapplication.model.TodoModel;
import java.util.ArrayList;

@Service
public class TodoService {

    private List<TodoModel> list = new ArrayList<>(); // In-memory list to store todos temporarily

    // Method to create a new todo

    public TodoModel createTodo(TodoModel todo) {
        list.add(todo);
        return todo;
    }

    // Method to get all todos
    public List<TodoModel> getList() {
        return list;
    }

    public TodoModel updateTodo(TodoModel todo){
      for(int i=0;i<list.size();i++){
        if(list.get(i).getId().equals(todo.getId())){
          list.set(i,todo);
          return todo;
        }
      }
      return null;

    }
    public void deletetodo(Long id){
      list.removeIf(t->t.getId().equals(id));
    }
    public List<TodoModel> createBulkTodos(List<TodoModel> todos){
      list.addAll(todos);
      return todos;
    }
    public List<TodoModel> updateBulkTodos(List<TodoModel> todos){
      for(TodoModel todo :todos){
        updateTodo(todo);
      }
      return todos;
    }
    public void deleteBulkTodos(List<String> ids){
      list.removeIf(todo -> ids.contains(todo.getId()));
    }
}

