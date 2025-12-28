# JVM Basics


## What is JDK, JRE, and JVM

JDK (Java Development Kit)  
JDK is used by developers to write and compile Java programs.  
It contains the Java compiler (javac), libraries, and tools.

JRE (Java Runtime Environment)  
JRE is used to run Java programs.  
It includes the JVM and standard Java libraries.

JVM (Java Virtual Machine)  
JVM is the engine that actually runs Java programs.  
It converts Java bytecode into machine code that the computer understands.


## What is Bytecode

When you compile a Java program, the Java compiler does not create machine code.  
It creates an intermediate file called **bytecode** (.class file).

This bytecode is understood by the JVM, not by the operating system.


## What does “Write Once, Run Anywhere” mean

Java programs are compiled into bytecode, not into machine-specific code.  
This bytecode can run on any computer that has a JVM installed.

This means the same Java program can run on Windows, Linux, or Mac without changing the code.  
Only the JVM changes for different operating systems, which makes Java portable and platform-independent.
