Exercise 1 – Design Patterns (Java)
This project demonstrates 6 commonly used design patterns in Java. 
## How to Run
1. Open the project in VS Code.
2. Compile a file:
   Ex:
    javac FactoryDemo.java
    java FactoryDemo
    OUTPUT:
        Drawing Circle
        Drawing Rectangle

Implemented Patterns
--------------------
1. Singleton

Class: Logger

Ensures only one instance of Logger exists.
Used getInstance() method to control access.

2. Factory

Class: ShapeFactory
Creates Circle and Rectangle objects without exposing creation logic.

3. Adapter

Class: StudentAdapter
Converts LegacyStudent to modern Student interface.

4. Composite

Classes: File and Folder
Treats individual files and folders uniformly.

5. Observer

Classes: Channel, Subscriber
When channel posts update, all subscribers are notified.

6. Command

Classes: Light, LightOnCommand, LightOffCommand
Encapsulates requests as objects (remote control simulation).

Sample Outputs
--------------
Singleton
[LOG] Singleton working!
Same object? true

Factory
Drawing Circle
Drawing Rectangle

Adapter
Student Name: Old System Student

Composite
Folder: MyDocs
File: a.txt
File: b.txt

Observer
Harshini received: New video uploaded!
Kasi received: New video uploaded!

Command
Light ON
Light OFF

Notes
-----
Each demo program is independent and has its own main method.
Logging and exception handling added wherever relevant.
