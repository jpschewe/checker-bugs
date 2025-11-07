package net.mtu.eggplant.checker;

import org.checkerframework.checker.initialization.qual.UnderInitialization;
import org.checkerframework.checker.nullness.qual.Nullable;

// https://github.com/typetools/checker-framework/issues/4567
public class NullNotNullable {

  public NullNotNullable() {
    this(null);
  }

  protected NullNotNullable(final @UnderInitialization @Nullable Object variableScope) {
  }
  
}

  
