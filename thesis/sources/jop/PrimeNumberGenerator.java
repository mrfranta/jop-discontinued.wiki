public class PrimeNumberGenerator implements 
    ValueGenerator<Integer, PrimeNumber> {
  
  public Class<Integer> getValueType() { 
    return Integer.class;
  }
  
  public Integer getValue(PrimeNumber params) {
    return generatePrime(params.min(), params.max());
  }

  public Integer generatePrime(int min, int max) {
    // algoritmus pro generování prvočísel
  }
}