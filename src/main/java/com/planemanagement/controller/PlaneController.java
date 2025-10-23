package com.planemanagement.controller;

import com.planemanagement.model.Person;
import com.planemanagement.model.Ticket;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class PlaneController {
    
    public int[] seat_row_a = new int[14];
    public int[] seat_row_b = new int[12];
    public int[] seat_row_c = new int[12];
    public int[] seat_row_d = new int[14];
    
    public Ticket[] ticket = new Ticket[52];
    public int ticket_count = 0;
    
    public PlaneController() {
        Arrays.fill(seat_row_a, 0);
        Arrays.fill(seat_row_b, 0);
        Arrays.fill(seat_row_c, 0);
        Arrays.fill(seat_row_d, 0);
        System.out.println("PlaneController initialized - All seats available");
    }
    
    @GetMapping("/seating-plan")
    public Map<String, Object> getSeatingPlan() {
        Map<String, Object> response = new HashMap<>();
        response.put("rowA", seat_row_a);
        response.put("rowB", seat_row_b);
        response.put("rowC", seat_row_c);
        response.put("rowD", seat_row_d);
        response.put("ticketCount", ticket_count);
        return response;
    }
    
    @PostMapping("/buy-seat")
    public Map<String, Object> buySeat(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            String row = ((String) request.get("row")).toLowerCase();
            int seat = ((Number) request.get("seat")).intValue();
            String name = (String) request.get("name");
            String surname = (String) request.get("surname");
            String email = (String) request.get("email");
            
            if (!validateName(name) || !validateName(surname)) {
                response.put("success", false);
                response.put("message", "Invalid name or surname. Only letters allowed.");
                return response;
            }
            
            if (!validateEmail(email)) {
                response.put("success", false);
                response.put("message", "Invalid email address.");
                return response;
            }
            
            char Row_letter = row.charAt(0);
            int Seat_number = seat - 1;
            int ticketNumber = Set_ticket_Number(Row_letter, Seat_number);
            
            Person person = new Person(name, surname, email);
            Ticket tkt = new Ticket();
            tkt.setSeat(seat);
            tkt.setRow(Row_letter);
            tkt.setPrice(set_ticket_price(seat));
            tkt.setPerson(person);
            
            if (Row_letter == 'a') {
                if (seat_row_a[Seat_number] == 1) {
                    response.put("success", false);
                    response.put("message", "Seat " + seat + " in row A is already booked!");
                    return response;
                }
                seat_row_a[Seat_number] = 1;
                ticket_count++;
                ticket[ticketNumber] = tkt;
                ticket[ticketNumber].save(Row_letter, Seat_number);
                response.put("success", true);
                response.put("message", "Seat " + seat + " in row A booked successfully!");
                response.put("ticket", tkt);
            } else if (Row_letter == 'b') {
                if (seat_row_b[Seat_number] == 1) {
                    response.put("success", false);
                    response.put("message", "Seat " + seat + " in row B is already booked!");
                    return response;
                }
                seat_row_b[Seat_number] = 1;
                ticket_count++;
                ticket[ticketNumber] = tkt;
                ticket[ticketNumber].save(Row_letter, Seat_number);
                response.put("success", true);
                response.put("message", "Seat " + seat + " in row B booked successfully!");
                response.put("ticket", tkt);
            } else if (Row_letter == 'c') {
                if (seat_row_c[Seat_number] == 1) {
                    response.put("success", false);
                    response.put("message", "Seat " + seat + " in row C is already booked!");
                    return response;
                }
                seat_row_c[Seat_number] = 1;
                ticket_count++;
                ticket[ticketNumber] = tkt;
                ticket[ticketNumber].save(Row_letter, Seat_number);
                response.put("success", true);
                response.put("message", "Seat " + seat + " in row C booked successfully!");
                response.put("ticket", tkt);
            } else if (Row_letter == 'd') {
                if (seat_row_d[Seat_number] == 1) {
                    response.put("success", false);
                    response.put("message", "Seat " + seat + " in row D is already booked!");
                    return response;
                }
                seat_row_d[Seat_number] = 1;
                ticket_count++;
                ticket[ticketNumber] = tkt;
                ticket[ticketNumber].save(Row_letter, Seat_number);
                response.put("success", true);
                response.put("message", "Seat " + seat + " in row D booked successfully!");
                response.put("ticket", tkt);
            }
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error: " + e.getMessage());
            e.printStackTrace();
        }
        
        return response;
    }
    
    @DeleteMapping("/cancel-seat")
    public Map<String, Object> cancelSeat(@RequestParam String row, @RequestParam int seat) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            int Seat_number = seat - 1;
            char Row_letter = row.toLowerCase().charAt(0);
            int ticketNumber = Set_ticket_Number(Row_letter, Seat_number);
            Ticket tkt = new Ticket();
            
            if (Row_letter == 'a') {
                if (seat_row_a[Seat_number] == 0) {
                    response.put("success", false);
                    response.put("message", "Seat " + seat + " in row A is not booked");
                    return response;
                }
                seat_row_a[Seat_number] = 0;
                ticket[ticketNumber] = null;
                tkt.cancel_seat_text_file(Row_letter, Seat_number);
                ticket_count--;
                response.put("success", true);
                response.put("message", "Seat " + seat + " in row A cancelled");
            } else if (Row_letter == 'b') {
                if (seat_row_b[Seat_number] == 0) {
                    response.put("success", false);
                    response.put("message", "Seat " + seat + " in row B is not booked");
                    return response;
                }
                seat_row_b[Seat_number] = 0;
                ticket[ticketNumber] = null;
                tkt.cancel_seat_text_file(Row_letter, Seat_number);
                ticket_count--;
                response.put("success", true);
                response.put("message", "Seat " + seat + " in row B cancelled");
            } else if (Row_letter == 'c') {
                if (seat_row_c[Seat_number] == 0) {
                    response.put("success", false);
                    response.put("message", "Seat " + seat + " in row C is not booked");
                    return response;
                }
                seat_row_c[Seat_number] = 0;
                ticket[ticketNumber] = null;
                tkt.cancel_seat_text_file(Row_letter, Seat_number);
                ticket_count--;
                response.put("success", true);
                response.put("message", "Seat " + seat + " in row C cancelled");
            } else if (Row_letter == 'd') {
                if (seat_row_d[Seat_number] == 0) {
                    response.put("success", false);
                    response.put("message", "Seat " + seat + " in row D is not booked");
                    return response;
                }
                seat_row_d[Seat_number] = 0;
                ticket[ticketNumber] = null;
                tkt.cancel_seat_text_file(Row_letter, Seat_number);
                ticket_count--;
                response.put("success", true);
                response.put("message", "Seat " + seat + " in row D cancelled");
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error: " + e.getMessage());
        }
        
        return response;
    }
    
    @GetMapping("/first-available")
    public Map<String, Object> findFirstAvailable() {
        Map<String, Object> response = new HashMap<>();
        
        for (int i = 0; i <= 13; i++) {
            if (seat_row_a[i] == 0) {
                response.put("row", "A");
                response.put("seat", i + 1);
                return response;
            }
        }
        for (int i = 0; i <= 11; i++) {
            if (seat_row_b[i] == 0) {
                response.put("row", "B");
                response.put("seat", i + 1);
                return response;
            }
        }
        for (int i = 0; i <= 11; i++) {
            if (seat_row_c[i] == 0) {
                response.put("row", "C");
                response.put("seat", i + 1);
                return response;
            }
        }
        for (int i = 0; i <= 13; i++) {
            if (seat_row_d[i] == 0) {
                response.put("row", "D");
                response.put("seat", i + 1);
                return response;
            }
        }
        
        response.put("message", "No seats available");
        return response;
    }
    
    @GetMapping("/tickets")
    public Map<String, Object> getAllTickets() {
        Map<String, Object> response = new HashMap<>();
        List<Ticket> ticketList = new ArrayList<>();
        double totalSales = 0.0;
        
        for (int i = 0; i < ticket.length; i++) {
            if (ticket[i] != null) {
                ticketList.add(ticket[i]);
                totalSales += ticket[i].getPrice();
            }
        }
        
        response.put("tickets", ticketList);
        response.put("totalSales", totalSales);
        return response;
    }
    
    @GetMapping("/search-ticket")
    public Map<String, Object> searchTicket(@RequestParam String row, @RequestParam int seat) {
        Map<String, Object> response = new HashMap<>();
        int Seat_number = seat - 1;
        char Row_letter = row.toLowerCase().charAt(0);
        int ticket_checker = Set_ticket_Number(Row_letter, Seat_number);
        
        if (ticket[ticket_checker] == null) {
            response.put("available", true);
            response.put("message", "Seat " + seat + " in row " + row.toUpperCase() + " is available");
        } else {
            response.put("available", false);
            response.put("ticket", ticket[ticket_checker]);
        }
        
        return response;
    }
    
    public double set_ticket_price(int seat_number) {
        double ticket_price = 0;
        if (seat_number >= 1 && seat_number <= 5) {
            ticket_price = 200;
        } else if (seat_number >= 6 && seat_number <= 9) {
            ticket_price = 150;
        } else {
            ticket_price = 180;
        }
        return ticket_price;
    }
    
    public boolean validateName(String input) {
        return input != null && input.matches("[a-zA-Z]+");
    }
    
    public boolean validateEmail(String input) {
        if (input == null) return false;
        String emailRegex = "^(.+)@(.+)$";
        Pattern style = Pattern.compile(emailRegex);
        Matcher same = style.matcher(input);
        return same.matches();
    }
    
    public int Set_ticket_Number(char Row_letter, int Seat_number) {
        int TN = 1;
        if (Row_letter == 'a') {
            TN = Seat_number;
        } else if (Row_letter == 'b') {
            TN = Seat_number + 14;
        } else if (Row_letter == 'c') {
            TN = Seat_number + 26;
        } else if (Row_letter == 'd') {
            TN = Seat_number + 38;
        }
        return TN;
    }
}
