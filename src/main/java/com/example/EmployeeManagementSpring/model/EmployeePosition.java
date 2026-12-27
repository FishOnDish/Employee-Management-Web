package com.example.EmployeeManagementSpring.model;

public enum EmployeePosition {
    FULL_TIME("Full-Time"),
    PART_TIME("Part-Time"),
    MANAGER("Manager");

    private final String position;

    EmployeePosition(String position) {
        this.position = position;
    }

}
