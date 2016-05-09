public class PrimeNumberGenerator implements 
                 ValueGenerator<Integer, PrimeNumber> {
  public Class<Integer> getValueType() { 
    return Integer.class;
  }
  
  public Integer getValue(PrimeNumber params) {
    return generatePrime(params.min(), params.max());
  }

  // metoda obsahující algoritmus pro generování prvočísel
  public Integer generatePrime(int min, int max) { ... }
}