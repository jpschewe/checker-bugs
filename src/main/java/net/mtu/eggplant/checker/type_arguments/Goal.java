package net.mtu.eggplant.checker.type_arguments;


public class Goal extends AbstractGoal {

  public Goal(final boolean required) {
    mRequired = required;
  }

  @Override
  public boolean isComputed() {
    return false;
  }

  private boolean mRequired;

  public boolean isRequired() {
    return mRequired;
  }
  
}
