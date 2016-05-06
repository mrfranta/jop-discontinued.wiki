  protected final void configure() throws BindingException {
    bind(Ignore.class).to(IgnoreStrategy.class);
    bind(NewInstance.class).to(NewInstanceStrategy.class);
    bind(NullValue.class).to(NullValueStrategy.class);
    ...
  }