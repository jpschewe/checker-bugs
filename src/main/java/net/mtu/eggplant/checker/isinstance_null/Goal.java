package net.mtu.eggplant.checker.isinstance_null;

import java.util.*;

public class Goal extends AbstractGoal {

  private final List<RubricRange> mRubric = new LinkedList<>();

  public List<RubricRange> getRubric() {
    return Collections.unmodifiableList(mRubric);
  }
  
}
