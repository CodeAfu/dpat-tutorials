package com.ias.lsp.models;

public class LSPRectangle implements LSPShape {
    protected int width;
    protected int height;

    public LSPRectangle() {
    }

    public LSPRectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getArea() {
        return this.width * this.height;
    }
}
