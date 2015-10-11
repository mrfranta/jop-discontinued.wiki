<p align="justify">Class analyser is responsible for two main tasks – reading annotations in order to set up generators for the primitive attributes and analysing structure of generated classes in order to determine sequence of generating instances, setting up references and generate dependent attributes (dependency between fields can be reached by annotation <code>@Expression</code>). While parsing annotations is a simple task, working with dependencies brings several problems.</p>

## Types of dependencies

<p align="justify">There are three types of dependencies that might occur during generating data. The most straightforward is a dependency of one attribute on one or more other attributes from the same class. This can happen even when generating is not recursive and all references are only set to <tt>null</tt>. More complicated situation is in case of dependency on another class or on attribute from another class. This can happen only when generating of data is recursive and the referenced classes are generated as well. The analyser is responsible for ordering process of generating in the way that all references can be assigned and all dependent attributes can be resolved.</p>

<p align="justify">In the current proposal, the attribute can be dependent only on the attributes of directly referred classes, not on arbitrary method calls from the referred classes. We have decided to use this limitation on order to be able to create order of generating only from the attribute definitions, without the need for analysis of the source text of all methods. Example is on the [Fig. 1]. In annotations within <tt>Class 1</tt> it is possible to use <tt>attr1</tt> and <tt>attr2</tt> from <tt>Class 1</tt> and <tt>attr1</tt> from <tt>Class 2</tt>. Attributes from <tt>Class 3</tt> and <tt>Class 4</tt> are not accessible.</p>

<p align="center"><img src="https://github.com/mrfranta/jop/wiki/images/attributes-visibility.png" alt="Visibility of the attributes" /></p>
<p align="center"><b>Fig. 1:</b> Visibility of the attributes</p>

## Dependencies within one class

<p align="justify">In case of dependency within one class, the ordering of generating operations is straightforward. The analyser is generating values in the following way:</p>
1. Create a set of all attributes <i>A</i> an empty set <i>N</i>.
2. Find all primitive attributes (attributes without any dependencies) and generate their value. Remove all such attributes from the set <i>A</i> and add them to the set <i>N</i>.
3. Search the set <i>A</i> for attributes dependent only on the elements from the set <i>N</i>. Move each such attribute from the set <i>A</i> to the set <i>N</i> and in the same time, generate its value (because it depends only on attributes from the set <i>N</i>, all required values have to already exists).
4. Repeat step 3 as long as the attributes from the set <i>A</i> are being moved. If no attribute was moved and the set <i>A</i> is not empty, the remaining attributes contains circular dependency and cannot be resolved. In this case, the generating process throws an exception with message which attributes and annotations caused the problem. 
