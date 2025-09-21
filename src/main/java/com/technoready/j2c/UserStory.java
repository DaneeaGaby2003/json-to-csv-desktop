package com.technoready.j2c;

import java.util.List;

/**
 * Representa una Historia de Usuario en el sistema.
 */
public class UserStory {
    public String id;
    public String user;
    public String requirement;
    public String description;
    public String priority;
    public String status;
    public Integer points;
    public String createdAt;
    public List<String> acceptanceCriteria;
    public List<String> tags;

    // Constructor vacío
    public UserStory() {}
}

