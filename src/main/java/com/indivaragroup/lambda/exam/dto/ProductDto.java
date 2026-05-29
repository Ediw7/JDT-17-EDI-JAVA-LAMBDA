package com.indivaragroup.lambda.exam.dto;

public class ProductDto {
    private String name;
    private String category;
    private String size;
    private double price;
    private boolean trending;


    public ProductDto(String name, String category, String size, double price, boolean trending) {
        this.name = name;
        this.category = category;
        this.size = size;
        this.price = price;
        this.trending = trending;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getSize() {
        return size;
    }

    public double getPrice() {
        return price;
    }

    public boolean isTrending() {
        return trending;
    }

    @Override
    public String toString() {
        return name + "-" + category + "-" + size + "-" + price;
    }

}
