package org.example.expensetrackerui.model;

import lombok.Data;

@Data
public class AuthRequest {
    private String fullName;
    private String username;
    private String password;
}
