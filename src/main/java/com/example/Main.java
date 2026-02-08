package com.example;

interface Shape {
void draw();
}
class Rectangle implements Shape {
@Override
public void draw() {
// Code to draw a rectangle
}
}
class Square implements Shape {
@Override
public void draw() {
// Code to draw a square
}
}

public class Main {
	public static void main(String[] args) {
		Shape rectangle = new Rectangle();
		Shape square = new Square();

		rectangle.draw();
		square.draw();
	}
}