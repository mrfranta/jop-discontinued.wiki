<p align="justify">Class analyser is responsible for two main tasks – reading annotations in order to set up generators for the primitive attributes and analysing structure of generated classes in order to determine sequence of generating instances, setting up references and generate dependent attributes (dependency between fields can be reached by annotation <a href="https://github.com/mrfranta/jop/wiki/Expressions"><code>@Expression</code></a>). While parsing annotations is a simple task, working with dependencies brings several problems.</p>

## Types of dependencies

<p align="justify">There are three types of dependencies that might occur during generating data. The most straightforward is a dependency of one attribute on one or more other attributes from the same class. This can happen even when generating is not recursive and all references are only set to <tt>null</tt>. More complicated situation is in case of dependency on another class or on attribute from another class. This can happen only when generating of data is recursive and the referenced classes are generated as well. The analyser is responsible for ordering process of generating in the way that all references can be assigned and all dependent attributes can be resolved.</p>

<p align="justify">In the current proposal, the attribute can be dependent only on the attributes of directly referred classes, not on arbitrary method calls from the referred classes. We have decided to use this limitation on order to be able to create order of generating only from the attribute definitions, without the need for analysis of the source text of all methods. Example is on the [Fig. 1]. In annotations within <tt>Class 1</tt> it is possible to use <tt>attr1</tt> and <tt>attr2</tt> from <tt>Class 1</tt> and <tt>attr1</tt> from <tt>Class 2</tt>. Attributes from <tt>Class 3</tt> and <tt>Class 4</tt> are not accessible.</p>

<p align="center"><img src="https://github.com/mrfranta/jop/wiki/images/attributes-visibility.png" alt="Visibility of the attributes" /></p>
<p align="center"><b>Fig. 1:</b> Visibility of the attributes</p>

## Dependencies within one class

<p align="justify">In case of dependency within one class, the ordering of generating operations is straightforward. The analyser is generating values in the following way:</p>

<ol>
 <li><p align="justify">Create a set of all attributes <i>A</i> an empty set <i>N</i>.</p></li>
 <li><p align="justify">Find all primitive attributes (attributes without any dependencies) and generate their value. Remove all such attributes from the set <i>A</i> and add them to the set <i>N</i>.</p></li>
 <li><p align="justify">Search the set <i>A</i> for attributes dependent only on the elements from the set <i>N</i>. Move each such attribute from the set <i>A</i> to the set <i>N</i> and in the same time, generate its value (because it depends only on attributes from the set <i>N</i>, all required values have to already exists).</p></li>
 <li><p align="justify">Repeat step 3 as long as the attributes from the set <i>A</i> are being moved. If no attribute was moved and the set <i>A</i> is not empty, the remaining attributes contains circular dependency and cannot be resolved. In this case, the generating process throws an exception with message which attributes and annotations caused the problem.</p></li>
</ol>

## Annotations for the class dependency

<p align="justify">It is possible to use the annotations in order to control generating of the whole graph of dependent objects. We are using four strategies to do so.</p>

### Strategy _Ignore_

<p align="justify">At first, it is possible to forbid the generating of referred object by using annotation <code>@Ignore</code>. In such case will be the annotated field skipped and no value will be generated for that field. Also the value of the field won't be changed. This is <strong>default strategy</strong> - if the field has no annotation, this strategy will be used. An example of an annotation usage:</p>

```java
@Ignore
public Animal animal; // the value will be null
@Ignore
public Animal cat = new Cat(); // the value won't be changed
public Animal dog = new Dog(); // the value won't be also changed
```

### Strategy _NullValue_

<p align="justify">Next way how to forbid generating of referred object is by using annotation <code>@NullValue</code>. In such case the reference will be set on <code>null</code> and the dependency will not be created. Also the value of the field will be "replaced". This annotation can be also used for primitive types for which will be used default value (for example 0 for numeric types). An example of an annotation usage:</p>

```java
@NullValue
public Animal animal; // the value will be null
@NullValue
public Animal cat = new Cat(); // the value will be changed to null
@NullValue
public int animalsCount = 10; // the value will be changed to 0 (default value)
```

### Strategy _NewInstance_

<p align="justify">It's also possible to assign creation of new instance, by using annotation <code>@NewInstance</code>. In such case, the class that will be used to create new instances have to be supplied (as the reference is usually typed only to the interface), and the reference will be assigned to a new instance of provided class.</p>

<p align="justify">The way how to provide the target class is usage of additional annotation:</p>
<ul>
 <li><p align="justify"><code>@TargetClass(Cat.class)</code> which will use the <i>Cat</i> class for new instance.</p></li>
 <li><p align="justify"><code>@TargetClassForName("domain.Cat")</code> which will use the <i>domain.Cat</i> class with fully qualified name for new instance.</p></li>
 <li><p align="justify"><code>@RandomClass(value = {Cat.class, Dog.class}, probabilities = {0.5, 0.5})</code> where <em>Cat</em> and <em>Dog</em> are classes from <em>classpath</em> which can be used for new instance, and the probabilities array that is used as a parameter for the categorical distribution generator.</p></li>
 <li><p align="justify"><code>@RandomClassForName(value = {"domain.Cat", "domain.Dog"}, probabilities = {0.5, 0.5})</code> which is very similar to first one. Only change is in list of classes where <em>domain.Cat</em> and <em>domain.Dog</em> are fully qualified names of classes that will be looked up by analyser in the <em>classpath</em>.</p></li>
 <li><p align="justify"><code>@CustomClassProvider(RandomPersonClassProvider.class)</code> which uses given implementation of <em>ClassProvider</em> interface for getting of target class for new instance.</p></li>
 <li><p align="justify"><em>Custom annotation</em> which has to annotated by helper annotation <code>@ClassProvider</code>. This annotation has to be binded in relevant factory (<code>ClassProviderFactory</code>) to implementation of a <code>ClassProvider</code> interface.</p></li>
</ul>

<p align="justify">Example of custom annotation usage:</p>

<b>Annotation</b>
```java
// Animal.class isn't required parameter, it helps
// analyzer to detect incorrect annotating
@ClassProviderAnnotation(Animal.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface RandomAnimalClass {
  public double cuteness();
}
```

<b>Implementation of <em>ClassProvider</em> interface</b>
```java
public class RandomAnimalClassProvider implements ClassProvider<RandomAnimalClass> {
  public Class<?> get(RandomAnimalClass params) {
    if (params.cuteness() >= 0.75) {
      return Cat.class;
    }
    else if (params.cuteness() >= 0.25) {
      return Dog.class;
    }
    else {
      return Rat.class;
    }
  }
}
```

<b>Annotation usage</b>
```java
@NewInstance
@RandomAnimalClass(cuteness = 0.75)
public Animal pet; // the instance of Cat will be set
```

### Strategy _SearchInstance_

<p align="justify">The last case is using of already existing instance. In such case, the annotation is <code>@SearchInstance</code>. Like as in previous case, this annotation can be combined with another annotation which specifies rules for searching of wanted instance:</p>
<ul>
 <li><p align="justify"><code>@CustomInstanceMatcher(UserWithId12345Matcher.class)</code> which uses given implementation of <em>InstanceMatcher</em> interface (has only one method <em>matches</em> returning boolean value whatever the entered object matches to criteria) for searching of existing class (<em>User</em> with <em>id = 12345</em>).</li>
 <li><p align="justify"><em>Custom annotation</em> which has to annotated by helper annotation <code>@InstanceMatcherAnnotation</code>. This annotation has to be binded in relevant factory (<code>InstanceMatcherFactory</code>) to implementation of a <code>InstanceMatcher</code> interface (analoguously to example in <a href="https://github.com/mrfranta/jop/wiki/Class-analyser#strategy-newinstance"><i>NewInstance</i> strategy</a>).</p></li>
</ul>

<p align="justify">For matching instances can be used library (or principles from library) <em>Hamcrest matchers</em> [1].</p>

<p align="justify">The analyser keeps collections of already created instances of each class, so it can lookup the required instance and assign it to the appropriate reference. It is possible to use this annotation without supplying <em>InstanceMatcher</em>, in such case random instance from the collection will be selected. Unlike the <i>NewInstance</i> strategy, using of this annotation can lead to the circular dependency. Searching can be used only for classes that were created by <i>NewInstance</i>  strategy.</p>

## Generating of dependent classes

<p align="justify">When recursive generating is used, the whole process is divided into two steps. At first, all instances are generated and connected via references. In the second step, the dependencies between their primitive attributes are resolved and their values are generated. It is possible that the data objects contains a circular dependency, but unlike the circular dependency between attributes, this can be solved by dependency injection.<!-- As all references are set using appropriate setter methods, the process of setting reference can be postponed.--></p>

<p align="justify">The algorithm for generating instances works as follows:</p>

<ol>
  <li><p align="justify">Start from the generated class.</p></li>
  <!-- <li><p align="justify">Load the class annotation.</p></li> -->
  <li><p align="justify">Check if the class is already in the dependency graph. If it is so, mark this dependency as <code>null</code>.<br />
Else add class as a node to the dependency graph. Store all annotations in the node.</p></li>
  <li><p align="justify">Search for all attributes with <code>@NewInstance</code> annotation. Process each such class recursively from the point 2.</p></li>
</ol>

<p align="justify">This creates a tree of dependencies, with all classes that should be newly generated. Note, that the <i>NewInstance</i> strategy means, that the new classes are always created, so circular dependency is not allowed in this case. It would lead to an infinite recursion. Instead, when the references are set, such reference is set as <code>null</code>.</p>

<p align="justify">When the dependency graph is finished, the creation of instances of all classes starts. The analyser keeps collections of references for each generated class that will be used for the <i>SearchInstance</i> strategy. The generating is performed using the dependency graph in following way:</p>

<ol>
  <li><p align="justify">Create an empty set <i>A<sub>i</sub></i> for attributes and empty set <i>S<sub>i</sub></i> for nodes that will require later dependency injection.</p></li>
  <li><p align="justify">Start from the generated class.</p></li>
  <li><p align="justify">Generate an empty instance of class.</p></li>
  <li><p align="justify">Add the instance to an appropriate collection.</p></li> 
  <li><p align="justify">Search for all attributes of the class. Add them to the set <i>A<sub>i</sub></i>.</p></li>
  <li><p align="justify">Search for all attributes with <code>@SearchInstance</code> annotation. Add these nodes to the set <i>S<sub>i</sub></i>.</p></li>
  <li><p align="justify">Search for all successor in the graph. Generate the empty instance of successors.</p></li>
  <li><p align="justify">Set up references in the processed instance to the successors’ instances.</p></li>
  <li><p align="justify">Process each successor recursively from point 4.</p></li>
</ol>

<p align="justify">Now the <i>SearchInstance</i> strategy can be processed. <i>SearchInstance</i> is not creating new instances, so it can work only with instances of classes that were created due to a <i>NewInstance</i> strategy. As it is not possible to determine which classes will be created without analysing recursively all classes’ definitions, it cannot be processed during the graph generating. Furthermore, the searching requires that the instances of referenced classes already exists.</p>

<p align="justify">As the set <i>S<sub>i</sub></i> was created for each instance, we can use it for the dependency injection instead of new searching of dependency graph. Because the search is performed only over the existing instances, it is sufficient to take each element from this set and look up for the required dependencies, using their properties. If the dependent element is not found, the reference is set to <code>null</code>.</p>

<p align="justify">The last part of the generating process is generating of primitive attributes. They may depend on the other attribute from the same class or on the attributes of the classes directly referenced from the class. We have the information about attributes already stored in the set <i>A<sub>i</sub></i>, so we can use it in the similar way as section <a href="#dependencies-within-one-class">Dependencies within one class</a>. Although the attributes are now scattered over multiple classes, the same algorithm will work for their ordering.</p>

***

[1] _Hamcrest, Hamcrest matchers, [http://hamcrest.org/JavaHamcrest/javadoc/1.3/org/hamcrest/Matchers.html](http://hamcrest.org/JavaHamcrest/javadoc/1.3/org/hamcrest/Matchers.html)_