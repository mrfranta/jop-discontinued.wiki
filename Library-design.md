<p align="justify">Our main goal is to create a tool that will allow to generate testing data from classes’ definition enriched for specific annotations. This way, the structure of data is easily visible from the application source text and is not hidden in the text of tests. The same definitions are used in all tests, so it helps to tester to avoid errors caused by code repetition and corrections only in some copies.</p>

<p align="justify">From the testing point of view, the new annotations servers as a detailed specification of data type of each generated attribute. For example, instead of working only with information that the attribute is a <em>double number</em>, the annotations can specify that the value have a <em>normal distribution</em> with specific <em>mean</em> and <em>standard deviation</em>, and when necessary also with <em>minimal</em> and <em>maximal</em> value that crops the highest and lowest values (in cases like human height). Furthermore, it might be specified that the value is a stochastic function of another attribute. The same approach is used not only for numbers, but also for strings. The annotations are determining the desired structure of strings, such as IP address, car plate number or in more general cases the language characteristics. In case that the attribute is a reference on another object, it is possible to specify the class that should be used to generate the value.</p>
 
<p align="justify">It should be noted, that despite the fact that the idea of connecting definition of data objects with description of data characteristics is general and can be used in any programming language, the implementation is specific for each language. Especially because we want to keep the generating as general as possible, and so we are using mechanisms that allow us to analyse the structure of generated classes on runtime, instead of analysing their source texts. Java language allows this using a reflection [1], in other languages equivalent mechanism have to find in order to implement this technique.</p>

## Structure of the library

<p align="justify">The library is composed from two main parts – a class analyser and objects populator (API) which uses (random) generators. The (random) generators may be considered and third part of this library.</p>

<p align="justify">The class analyser is responsible for loading the classes that should be instantiated for the testing and searching for their attributes and the annotations connected to them. The analyser also process the dependencies between the classes, in order to be able to generate references to other objects. As the annotations are compiled into the bytecode, they can be directly accessed by reflection mechanism and there is no need for direct analysis of the source code of the classes.</p>

<!-- Not entirely clear -->
<p align="justify">Java objects populator allows easily generate large collections of random data and access the annotations that specifies the behaviour of the generators. Most important are methods <tt>generate()</tt> and <tt>generateSingle()</tt>, that are able to provide collections of randomly generate objects. Each method takes as a parameter a class that should be used for generating and overloaded version also takes as parameter the count of the required instances.</p>

<p align="justify">The method <tt>generateSingle()</tt> provides only instances of the passed class, with all references to other classes set on <tt>null</tt>, while method <tt>generate()</tt> will attempt to generate also instances of the referenced classes and thus create a graph structure (without circles).</p>

<!--
<p align="justify">Java objects populator allows easily generate large collections of random data and access the annotations that specifies the behaviour of the generators. Most important are methods <tt>generate()</tt>, <tt>generateSingle()</tt> and <tt>generateRecusively()</tt>, that are able to provide collections of randomly generate objects. Each method takes as a parameter a class that should be used for generating and overloaded version also takes as parameter the count of the required instances.</p>

<p align="justify">The method <tt>generateSingle()</tt> provides only instances of the passed class, with all references to other classes set on <tt>null</tt>, while method <tt>generate()</tt> will attempt to generate also instances of the referenced classes and thus create a graph structure (without circles). Method <tt>generateRecusively()</tt> is similar to method <tt>generate()</tt> but takes as an additional parameter a maximal depth for recursion of generating. This method allows to graph structure have circles.</p>
-->

<p align="justify">The third part, (random) generators, is responsible for generating of values according to the rules given in annotations and also for the analysis of the class dependencies, when the references on the other classes should be added as well.</p>

## Using of the library

<p align="justify">This library is intended to be used as a tool that simplifies writing of tests. It was designed to work with the <em>JavaBeans</em> (<a href="https://en.wikipedia.org/wiki/Plain_Old_Java_Object" title="Plain Old Java Object">POJO</a>s), i.e. classes that have setters and getters for each attribute, empty constructor and are intended for carrying data in the application. Because the generating of the instances is automated and depends on the reflection, it is necessary to set up attributes of each instance using the setters, as each setter deals only with one attribute. In multiple parameter constructor it is not possible to find pairing between parameters and attributes and thus to choose the order of generated values that would be used in the constructor.</p>

<p align="justify">Because of that a lot of <em>Java</em> objects which are used in programs aren't in exact form of <em>JavaBeans</em>, it was decided that this library won't require existence getter and/or setter for each attribute. Also getters and/or setters for attributes may not have public access. In case of constructors will be supported a non-public constructor and constructors with multiple attributes. These functional extensions will be supported by correct annotations.</p>

<p align="justify">For change of access to object field can be used annotation <code>@Access</code> which can have two values:</p>
<ul>
 <li><span style="text-align:justify;"><code>AccessType.FIELD</code> for direct access to fields using reflection.</span></li>
 <li><span style="text-align:justify;"><code>AccessType.PROPERTY</code> for access to fields using getters and setters which may not have public access.</span></li>
</ul>

<p align="justify">In case that <em>Object</em> has multiple constructors, it is possible to prevent ambiguity using annotation <code>@Constructor</code>, which marks the constructor that will be used for construction. For constructor parameters can be used annotations for generating values of fields. If there will be no annotation for any of the constructor parameters, their default value will be used.</p>

<p align="justify">The process of library usage is shown on [Fig. 1]. The library can works with general <em>Java</em> objects, but without annotations, it cannot create data that will resemble the real ones – only to generate data from the whole space of each attribute type. So the first thing testers or programmers have to do is to create appropriate annotation of each attribute they want to randomly generate. Syntax and examples of the specific annotations will be in the next section. Then, when the tests are created, testers can use generating methods and obtain list of the instances that can be used in further testing.</p> 

<p align="center"><img src="https://github.com/mrfranta/jop/wiki/images/library-usage.png" alt="Basic usage of the library" /></p>
<p align="center"><b>Fig. 1:</b> Basic usage of the library</p>

***

[1] _Forman, I.F., Forman, N.: Java Reflection in Action, Manning Publications, ISBN 978-1932394184 (2004)_
