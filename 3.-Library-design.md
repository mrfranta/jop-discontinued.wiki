# 3 Library design

Our main goal is to create a tool that will allow to generate testing data from classes’ definition enriched for specific annotations. This way, the structure of data is easily visible from the application source text and is not hidden in the text of tests. The same definitions are used in all tests, so it helps to tester to avoid errors caused by code repetition and corrections only in some copies.

From the testing point of view, the new annotations servers as a detailed specification of data type of each generated attribute. For example, instead of working only with information that the attribute is a double number, the annotations can specify that the value have a normal distribution with specific mean and standard deviation, and when necessary also with minimal and maximal value that crops the highest and lowest values (in cases like human height). Furthermore, it might be specified that the value is a stochastic function of another attribute. The same approach is used not only for numbers, but also for strings. The annotations are determining the desired structure of strings, such as IP address, car plate number or in more general cases the language characteristics. In case that the attribute is a reference on another object, it is possible to specify the class that should be used to generate the value.
 
It should be noted, that despite the fact that the idea of connecting definition of data objects with description of data characteristics is general and can be used in any programming language, the implementation is specific for each language. Especially because we want to keep the generating as general as possible, and so we are using mechanisms that allow us to analyse the structure of generated classes on runtime, instead of analysing their source texts. Java language allows this using a reflection [7], in other languages equivalent mechanism have to find in order to implement this technique.

***

[7] _Forman, I.F., Forman, N.: Java Reflection in Action, Manning Publications, ISBN 978-1932394184 (2004)_
