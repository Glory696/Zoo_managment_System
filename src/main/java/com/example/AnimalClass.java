package com.example;


class Lion extends Vertebrate {
    private String maneColor;

    public Lion(String name, int age, double weight, String maneColor) {
        super(name, age, weight);
        this.maneColor = maneColor;
    }

    public String getManeColor() {
        return maneColor;
    }

    public void setManeColor(String maneColor) {
        this.maneColor = maneColor;
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " рычит: РРРРРР!");
    }

    @Override
    public void feed() {
        System.out.println(getName() + " ест мясо");
    }

    public void hunt() {
        System.out.println(getName() + " охотится");
    }
}


class Elephant extends Vertebrate {
    private double tuskLength;

    public Elephant(String name, int age, double weight, double tuskLength) {
        super(name, age, weight);
        this.tuskLength = tuskLength;
    }

    public double getTuskLength() {
        return tuskLength;
    }

    public void setTuskLength(double tuskLength) {
        this.tuskLength = tuskLength;
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " трубит: УУУУУУ!");
    }

    @Override
    public void feed() {
        System.out.println(getName() + " ест фрукты и овощи");
    }

    public void sprayWater() {
        System.out.println(getName() + " брызгается водой");
    }
}

class Snake extends Reptile {
    private double length;
    private boolean isVenomous;

    public Snake(String name, int age, double weight, double bodyTemperature,
                 double length, boolean isVenomous) {
        super(name, age, weight, bodyTemperature);
        this.length = length;
        this.isVenomous = isVenomous;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public boolean isVenomous() {
        return isVenomous;
    }

    public void setVenomous(boolean venomous) {
        isVenomous = venomous;
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " шипит: Шшшшшш!");
    }

    @Override
    public void feed() {
        System.out.println(getName() + " ест грызунов");
    }

    public void shedSkin() {
        System.out.println(getName() + " сбрасывает кожу");
    }
}