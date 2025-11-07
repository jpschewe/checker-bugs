package net.mtu.eggplant.checker.type_arguments;

public abstract class AbstractGoal extends GoalElement {
  
  public abstract boolean isComputed();

  @Override
  public boolean isGoal() {
    return true;
  }
  
}
