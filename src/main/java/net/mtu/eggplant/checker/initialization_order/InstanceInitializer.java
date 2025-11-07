package net.mtu.eggplant.checker.initialization_order;

import org.checkerframework.checker.initialization.qual.UnknownInitialization;

public class InstanceInitializer {

  private final Object obj = new Object();

  public InstanceInitializer() {
    method();
  }

  private void method(@UnknownInitialization(InstanceInitializer.class) InstanceInitializer this) {
  }


}
