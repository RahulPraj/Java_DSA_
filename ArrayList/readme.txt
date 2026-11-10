INTRODUCTION TO ARRAYLISTS IN JAVA
==================================

1. WHAT IS AN ARRAYLIST?
------------------------
- ArrayList is a ready-made class in Java.
- It is available in the java.util package.
- It is used to store multiple values in one variable.
- It stores elements in sequence, one after another. This is why
  ArrayList is considered a linear data structure.
- We can access its elements using their index, starting from 0.

2. ARRAY VS ARRAYLIST
---------------------

A) ARRAY
- Fixed size:
  Once an array is created, its size cannot be increased or decreased.
  For example, new int[5] creates an array that can store exactly
  5 elements.

- Can store primitive data types:
  An array can directly store primitive values such as int, char,
  boolean, double, float, byte, short and long.

- Example:
  int[] numbers = new int[5];
  numbers[0] = 10;

B) ARRAYLIST
- Dynamic size:
  An ArrayList can grow when we add elements and become smaller when
  we remove elements. We do not need to decide its final size in advance.

- Cannot store primitive types directly:
  ArrayList stores objects, not primitive values. To store primitive
  values, we use their corresponding Wrapper Classes.

- Example:
  ArrayList<Integer> numbers = new ArrayList<>();
  numbers.add(10);

  Here, Integer is the wrapper class for int.
  Java automatically converts int to Integer when adding the value.
  This automatic conversion is called autoboxing.

3. PRIMITIVE TYPES AND THEIR WRAPPER CLASSES
-------------------------------------------

Primitive Type       Wrapper Class
------------         -------------
byte                 Byte
short                Short
int                  Integer
long                 Long
float                Float
double               Double
char                 Character
boolean              Boolean

Example:
- int is a primitive data type.
- Integer is its corresponding wrapper class.
- ArrayList<Integer> can store integer values as Integer objects.

4. HOW TO CREATE AN ARRAYLIST
-----------------------------

First, import the ArrayList class:

import java.util.ArrayList;

Then create an ArrayList:

ArrayList<Integer> numbers = new ArrayList<>();

Here:
- ArrayList is the class name.
- Integer tells Java what type of values the list will store.
- numbers is the name of the ArrayList.
- new ArrayList<>() creates an empty ArrayList.

5. IMPORTANT POINTS TO REMEMBER
-------------------------------
- Array has a fixed size; ArrayList has a dynamic size.
- Arrays can store primitive values directly.
- ArrayList stores objects, so wrapper classes are used for primitive
  types.
- ArrayList maintains the order in which elements are added.
- ArrayList allows duplicate values.
- ArrayList uses indexes, starting from 0, to access elements.
- ArrayList is useful when the number of elements may change while
  the program is running.

NOTE:
ArrayList is called a linear data structure because its elements are
organized in a sequence. This describes how we work with the elements;
it does not mean that we must think of them as being physically stored
in one straight line in memory.

Java Collection Framework
in which we have inbuild classes and object that we use .