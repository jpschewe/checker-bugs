package net.mtu.eggplant.checker.type_arguments;

import java.io.Serializable;

import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;
import org.checkerframework.checker.nullness.qual.Nullable;

public abstract class GoalElement implements Serializable {

  public abstract boolean isGoal();

}
