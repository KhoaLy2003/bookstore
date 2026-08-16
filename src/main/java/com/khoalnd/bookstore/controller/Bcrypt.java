package com.khoalnd.bookstore.controller;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;


public class Bcrypt {

        public static void main(String[] args) {
            String password = "123";

            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            String encodedPassword = encoder.encode(password);

            System.out.println("Encoded Password: " + encodedPassword);
        }
}
