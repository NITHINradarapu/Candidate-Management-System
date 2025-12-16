package com.wipro.candidate.util;

public class WrongDataException extends Exception {
    
    /**
     * Override the toString() method of the Object class 
     * and return a String "Data Incorrect"
     */
    @Override
    public String toString() {
        return "Data Incorrect";
    }
}
