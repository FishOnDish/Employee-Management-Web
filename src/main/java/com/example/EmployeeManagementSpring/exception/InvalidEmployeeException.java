package com.example.EmployeeManagementSpring.exception;

public class InvalidEmployeeException extends Exception{
    public InvalidEmployeeException(String message){
        super(message);
    }

    public static class InvalidInputException extends  InvalidEmployeeException{
        public InvalidInputException(String message){
            super(message);
        }
    }

    public static class DuplicateEmployeeException extends InvalidEmployeeException{
        public DuplicateEmployeeException (int id){
            super("An employee with this ID (" + id + ") already exist!");
        }
    }

    public static class EmployeeNotFound extends InvalidEmployeeException{
        public EmployeeNotFound(int id){
            super("No employee found with this ID (" + id + ") !");
        }
    }
}
