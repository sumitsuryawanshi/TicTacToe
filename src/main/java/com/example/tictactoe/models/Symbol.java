package com.example.tictactoe.models;

import lombok.Data;

@Data
public class Symbol {
    private Character sym;

    public Symbol(Character sym) {
        this.sym = sym;
    }
}
