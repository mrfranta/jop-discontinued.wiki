<p align="justify">In order to ensure reliability of each application, testing is a vital part of software development process. As applications are more complex and their development is becoming more expensive, one of the most important issue is fast automation of each process that allows it. Many kinds of testing, such as unit tests are performed automatically, without need for a human tester. However, the creating of the tests is still mostly a manual process, where lot of code have to be created.</p>

<p align="justify">One of the issues of testing is obtaining of the test data. In some type of tests, for example when user interface is being tested, only simple values like numbers, dates or strings are used. However, when unit tests are focused on the core of the application, it is often necessary to work with creation of non-trivial testing objects, that are composed not only from simple attributes mentioned before, but also contains references on other objects and creates arbitrary complex structures. In such cases, testers have to manually setup all objects, before tests can be performed. This results in creating large methods composed only from invocation of appropriate constructors or setters. Maintaining of such methods can become difficult, as the structure of the data carrying classes can change over time and thus invalidate the whole test suite.</p>

<p align="justify">Furthermore, creating of large set of data is a tiring and repetitive task, so testers helps themselves by using random generators that are provided by most programming languages. These generators can be easily used for creating test data, but usually are designed only to generate numbers. In order to use them, test programmers have to have a detailed knowledge of data structure to choose parameters of the generators. Some attributes can be dependent on the others (for example weight and size of the object), and this dependency should be respected when their values are generated.  Furthermore, test created this way contains a lot of code strongly dependent on the structure of data carrying objects. When definition of these objects is changed, parts of the tests that sets up data have to be revised and changed accordingly. This is reducing benefits of automated testing and forces the testers to return to the tests with each new version.</p>

<p align="justify">Another problem is that the characteristics of the data for the test are not written anywhere in an explicit form, only as a parameters of the random number generators. This complicates the changes in the test parameters and makes the maintenance of the test more difficult.</p> 

## Simple motivational example

<p align="justify">Consider an application dealing with personal database. Each person is represented by an instance of class <tt>Person</tt>, with several attributes, such as <tt>name</tt>, <tt>weight</tt>, <tt>length</tt>, <tt>hairColor</tt> etc. When we want to perform a stress test that adds, removes and look up persons in the database, we need to generate several hundred or thousands instances of this class. In the same time the test can verify that the software is capable of computing statistics over the provided instances. The classical approach would be to create a generator of persons that will ensure that all attributes of each person are set up properly. In order to do so, the creator of the test have to know all attributes that should be set, and also to have a knowledge of their characteristics (for example what probabilistic distribution should be used to generate <tt>height</tt> or if there should be a relation between <tt>weight</tt> and <tt>height</tt> of the person). This generator can be used as long as the class <tt>Person</tt> is not changed. In typical application there can be dozens of classes like <tt>Person</tt>, that servers only to carry data and that need to be generated during testing, so creating a generator to all of them can be time consuming work.</p>

<p align="justify">We would like to have a tool that will be able to create instances of <tt>Person</tt> class in one call, according to the characteristics provided in human readable and understandable form. When random number generators are used, in the code of the test it is not obvious what is their parameters meaning, without analyzing the methods of the generator. It would be useful to have a declarative way of specifying these parameters on one place.</p>

<p align="justify">Furthermore, we would like to be able to generate new instances even when the class <tt>Person</tt> is changed, attributes are added or removed, without the need to change the test itself. When generating method is created, parameters of each person have to be set either as a constructor parameter or by invoking appropriate setter. We would like to have a tool that allows to generate persons dynamically, according to the current implementation of the <tt>Person</tt> class.</p>

## Related work

<p align="justify">Testing based on random data is well established both in literature and practice. In some cases, the generators are very complex - for example in [1] a random generator is used to test the compiler by randomly generating Pascal programs fulfilling provided grammar and testing many possible paths of compilation. Several other examples of using random generators are summarized in [2]. The random generators are also used to achieve better code coverage in testing [3]. However, most literature focused on testing deals with methods for creating data in deterministic way, in order to maximize code coverage of unit tests. 
Several tools that allows generating of complex test data exists, but they are mostly intended for use in web application or to test web services [4 - 6]. Typically, they allow to generate datasets in formats like <em>JSON</em> or <em>XML</em>, and use them as a result of web service or input for further processing. The definition of data structure is then separated from the rest of the program and tests, so it cannot dynamically react to changes in definition of data carrying objects.</p>
	
<p align="justify">In the following text, we often speak about random generated values – by this we always mean the pseudorandom values in fact, created by deterministic generators. We are not using the real random values.</p>

## Related projects

<p align="justify">Generators of random values for testing purposes. These generators generate data according seeds or parameters which have to be set by user. These generators can't automatically create and fill object (fill random values into all fields):</p>

* **random-data-generator**, [https://code.google.com/p/random-data-generator/](https://code.google.com/p/random-data-generator/)
* **datafactory**, [http://www.andygibson.net/blog/article/generate-test-data-with-datafactory/](http://www.andygibson.net/blog/article/generate-test-data-with-datafactory/)
* **java-faker**, [https://github.com/DiUS/java-faker](https://github.com/DiUS/java-faker)
* **jeneratedata**, [https://code.google.com/p/jeneratedata/](https://code.google.com/p/jeneratedata/) - this generator imitates behavior of generator of random data: [http://www.generatedata.com/](http://www.generatedata.com/)

<p align="justify">Next generator uses annotations for generating random values but can be used only for generating data for jUnit tests:</p>
* **feed4junit**, [http://sourceforge.net/projects/feed4junit/](http://sourceforge.net/projects/feed4junit/)

<p align="justify">Semiautomatic generator of Java objects which supports filling of random values into fields of object. For using this generator has to be speficied how the fields of object will be generated:</p>
* **jPopulator**, [https://github.com/benas/jPopulator](https://github.com/benas/jPopulator)

<p align="justify">Very similar library which supports automatic generating of Java objects which is driven by annotations:</p>
* **PODAM**, [http://jemos.co.uk/projects/podam](http://jemos.co.uk/projects/podam)

***

[1] _Bazzichi, F. and Spadafora, I.: An automatic generator for compiler testing. IEEE Trans on Software Engineering SE-8, pp 343-353 (1982)._

[2] _Wichmann, B.A.: Some Remarks About Random Testing, 
[http://www.npl.co.uk/scientific_software/publications/validation/random_testing.pdf](http://www.npl.co.uk/scientific_software/publications/validation/random_testing.pdf)_

[3] _McGraw, G.E. ; Schatz, M.A. ; Walton, C.C.: Genetic algorithms for dynamic test data generation, Automated Software Engineering, Proceedings., 12th IEEE International Conference, pp. 307 – 308 (1997)_

[4] _Mockaroo, [https://www.mockaroo.com/](https://www.mockaroo.com/)_

[5] _DTM Test XML Generator, [http://www.sqledit.com/xmlgenerator/](http://www.sqledit.com/xmlgenerator/)_

[6] _Redgate, [http://www.red-gate.com/products/sql-development/sql-data-generator/](http://www.red-gate.com/products/sql-development/sql-data-generator/)_