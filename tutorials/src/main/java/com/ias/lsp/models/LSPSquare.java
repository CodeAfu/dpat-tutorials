package com.ias.lsp.models;

public class LSPSquare implements LSPShape {
    private int side;
    
    public LSPSquare(int side) {
        this.side = side;
    }
    
    public int getSide() {
        return side;
    }

    public void setSide(int side) {
        this.side = side;
    }

    public int getArea() {
        return this.side * this.side;
    }
}
