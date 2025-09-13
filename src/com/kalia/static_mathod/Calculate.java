package com.kalia.static_mathod;

public interface Calculate {
static int  doSum(int x,int y) {
	return x+y;
}
static int getSquare(int x) {
	return x*x;
}
}
