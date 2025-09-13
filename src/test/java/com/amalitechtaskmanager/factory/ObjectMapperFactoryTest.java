package com.amalitechtaskmanager.factory;

import com.amalitechtaskmanager.factories.ObjectMapperFactory;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.amalitechtaskmanager.model.Task;

public class ObjectMapperFactoryTest {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = ObjectMapperFactory.getMapper();
        String json = "{\"taskId\":\"123\",\"name\":\"Test Task\",\"description\":\"A task\",\"status\":\"OPEN\",\"deadline\":\"2023-10-15T14:30:00\",\"userId\":\"user1\"}";
        Task task = mapper.readValue(json, Task.class);
        System.out.println(mapper.writeValueAsString(task));
    }
}