package com.planemanagement.model;

import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedWriter;

public class Ticket {
    private char row;
    private int seat;
    private double price;
    private Person person;

    public Ticket() {
    }

    public char getRow() {
        return row;
    }

    public int getSeat() {
        return seat;
    }

    public double getPrice() {
        return price;
    }

    public Person getPerson() {
        return person;
    }

    public void setRow(char row) {
        this.row = row;
    }

    public void setSeat(int seat) {
        this.seat = seat;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public void save(char row_letter, int seat_number) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(String.valueOf(row_letter) + (seat_number + 1) + ".txt"));
            writer.write("Ticket details: \nRow: " + row + "\nSeat: " + (seat + 1) + "\nPrice: " + price + "\n\nName: " + person.getName() + "\nSurname: " + person.getSurname() + "\nEmail: " + person.getEmail());
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void cancel_seat_text_file(char row_letter, int seat_number) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(String.valueOf(row_letter) + (seat_number + 1) + ".txt"));
            writer.write("");
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
