	@CollectionValue(size = 255, target = ArrayList.class)
	@GaussianGenerator(mean = 10, variance = 0.5)
	protected Collection<Double> collection;