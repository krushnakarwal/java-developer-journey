package com.multiple.interfaces;

public class Child implements Parent, GrandParent
{
	@Override
    public void show() {
        System.out.println("Child Method");
        Parent.super.show();      // Parent cha default method call
        GrandParent.super.show(); // GrandParent cha default method call
    }

    public static void main(String[] args) {
        Child obj = new Child();
        obj.show();
    }

}
