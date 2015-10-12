<p align="justify">We can divide generators into three main groups – number generators, text generators and other generators. Number generators are responsible for generating any numeric value, integer or float values. Text generators are used for creating strings, according to the rules based on the length, language or structure of the string. Other generators are responsible for generating of several Java objects with specific structure, such as <tt>Boolean</tt>, <tt>Enum</tt> etc.</p>
 
<p align="justify">Additionally to the generators we also need a tool that is responsible for analysis of the dependencies between generated objects and creating a dependency tree that is used to determine order of object creation and of setting of attributes.</p>

<p align="justify">When there is no annotation assigned to the attribute, the attribute will be ignored (like when the annotation <code>@Ignore</code> is used). In case that some attribute is annotated by <code>@NullValue</code> the default (for primitive types) or <code>null</code> value will be set.</code></p>

## Number generators

<p align="justify"><em>Java</em> have a capability for generating random numbers, however it contains only a limited number of generators for different probabilistic distributions. We will probably use library <em>Uncommons Maths</em> [1] that is available under <em>Apache Software Licence v. 2.0</em> and that provides among others a set of random number generators.</p>

<p align="justify">The tool so far supports <em>normal (Gaussian) distribution</em>, <em>uniform distribution</em>, <em>categorical distribution</em>, <em>binomial distribution</em>, <em>Poisson distribution</em> and <em>exponential distribution</em>.</p>
 
<p align="justify">For assigning a number generator to an attribute, a <code>@RandomNumber</code> annotation is used. The annotation allows to set the generator, its parameters, minimal and maximal values (the values generated out of this range are automatically cropped and new value is calculated, so this settings modifies the resulting probability distribution). Both continuous and discrete generators can be used for each data type. The generator is using following rules:</p>

<ul>
 <li><p align="justify">If the value is out of range for the attribute data type, new values are generated as long as suitable value appears (it will be cropped).</p></li>
 <li><p align="justify">If float value is assigned to an integer attributed, the value is truncated (not rounded - <em>Java</em>-like behavior).</p></li>
</ul>

<p align="justify">The annotation may look like this:</p>

<p><code>
@RandomNumber(distribution = DistributionType.GAUSS, params = {10, 0.5}, min = 5, max = 15)
</code></p>

<p align="justify">where attribute <code>params</code> containts parameters for random generator distribution. The parameters can be more complicated like in case of generator with categorical distribution:</p>

<p><code>
@RandomNumber(distribution = DistributionType.CATEGORICAL, params = {1, 0.2, 2, 0.5, 3, 0.3})
</code></p>

<p align="justify">where <code>params</code> of the distribution are formed by pairs. First value of pair is reserved for value and second value is reserved for its probability. To ensure that the sum of probabilities will be always 1, the values are automatically normalized. The confusing format of parameters is caused by unsupported multidimensional arrays in annotations.</p>

## Text generators

<p align="justify">Generating realistic strings is a common problem, solved for example by <em>RandomStringUtils</em> class from <em>Apache Commons project</em> [2]. However, this class can only generate random string of given length, with discrete uniform distribution of probability of each character occurrence. It is possible to choose which characters will be used and which omitted, but there are no other setting possibilities. Such strings are not very realistic representation of words in any language and it is difficult to use them as a representation of other string entities (such as colour codes or IP addresses) as well. In last years there was a great development in using markov chains to model natural languages on level of letters [4] or words [5], as well as for modelling of formal languages [6]. Most of this work is focused on the problem of speech recognition, but the same models can be used for generating of random texts or strings. Several examples of text generators can be found online, for example [3].</p>

<p align="justify">We are using two types of Markov chain generators – generators based on language characteristics, without additional information and generators based on patterns, given in the form of the regular expression.</p>

### Language based text generators

<p align="justify">Language based string generators uses Markov chains with given corpus.  The corpus serves to determine probability of one letter following another letter or sequence of letters [7]. We have corpuses for English and Czech languages, but it is possible to use another corpuses provided as files.</p>

<p align="justify">The Markov chains creates words from corpus according to the probability of one letter following another letter or sequence of letters that precedes. The simplest example can be given for the generator with depth 1. In such case, the process needs a table that gives the probability of each combination of two consequent letters (for example "h" follows "t" with probability 0.0253, "x" follows "t" with probability 0.0001, ...). The generators works in similar way as FSM, where each state of FSM is given by the last letter in generated word and the probability of transition to the next state (in another words probability of next generated letter) is determined from the table of letter combinations. The depth means, that only one preceding letter is used to determine the next one. It is possible to use higher depths, where the state is given by two or three preceding letters, but this rapidly leads to higher size of the probability table. We allow to use to Markov generators up to depth 4.</p>
 
<p align="justify">To demonstrate the purpose of depth, see following examples, showing words generated from English corpus, with different depths:</p>

<ul>
 <li><p align="justify">depth 1: <i>willine w angusat leseakefry rilfrarean cy icet st ce drns</i></p></li>
 <li><p align="justify">depth 2: <i>deas corty compappowl eappanite bent drat thead fly me nimiligirt</i></p></li>
 <li><p align="justify">depth 3: <i>lip broken fearly earinter yest cruel seasure inst collow femal</i></p></li>
 <li><p align="justify">depth 4: <i>hange push cause healthy sign housers stop hollow little circle</i></p></li>
</ul>

<p align="justify">You may notice, that with higher depth the real words starts to appear, as the probability table now contains not only letter pairs, but also actual words or parts of words up to depth length.</p>

<p align="justify">The annotation for this generator looks like this:</p>
<p><code>
@MarkovGenerator(langugage = "en", depth = 2, max = 6)
</code></p>

<p align="justify">The max value determines maximal number of characters in generated string. In probability table, the end of the word is usually considered to be a special character. But as the probability of the ending of the word is always given only by preceding character, not by actual length of generated word, unnaturally long words can be created and so it is better to limit maximal length of the words. Language determines which from the corpuses should be used. Alternatively, it is possible to specify file that contains probability table:</p>

<p><code>
@MarkovGenerator(corpus = "path/to/corpus", max = 6)
</code></p>

### Pattern based text generators

<p align="justify">Using arbitrary table itself allows to create markov generators based on patterns, but it is not the most convenient way of doing so. Thus we have created a generator based on regular expressions. This generator is working in similar way as Markov based, but instead of using probability table, it transforms the regular expression to FSM. The transitions again represents the generating of next character to string, but in this time, probability of all characters in each state is equal.The example of annotation follows:</p>

<p><code>
@RegularExpression(value = "[^0-9]*[12]?[0-9]{1,2}[^0-9]*", max = 6)
</code></p>

<p align="justify">This regular expression will generate strings representing numbers lesser than 300. Again, it is possible to limit the number of letters created by such generator, although in this example there is no actual need for that.</p> 

***

[1] _Uncommon math, [http://maths.uncommons.org/](http://maths.uncommons.org/)_

[2] _RandomStringUtils, [http://commons.apache.org/proper/commons-lang/javadocs/api-2.6/org/apache/commons/lang/RandomStringUtils.htm](http://commons.apache.org/proper/commons-lang/javadocs/api-2.6/org/apache/commons/lang/RandomStringUtils.htm)_

[3] _Akrin, B.: Markov chains based random word generation, [http://ben.akrin.com/?p=779](http://ben.akrin.com/?p=779)_

[4] _Rosenfeld, R.: Two decades of statistical language modeling: where do we go from here?, Proceedings of the IEEE, Volume 88,  Issue 8, pp. 1270 – 1278 (2002)_

[5] _Wallach, H.M.: Topic modeling: beyond bag-of-words. ICML '06 Proceedings of the 23rd international conference on Machine learning, pp 977-984 (2006)_

[6] _Prowell, S.J.: TML: a description language for Markov chain usage models, Information and Software Technology, Volume 42, Issue 12, pp. 835–844 (2000)_

[7] _Bermaud, P.: Markov Chains: Gibbs Fields, Monte Carlo Simulation, and Queues (Texts in Applied Mathematics), Springer; Corrected edition, ISBN 978-0387985091 (2008)_

