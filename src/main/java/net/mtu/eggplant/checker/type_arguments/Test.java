package net.mtu.eggplant.checker.type_arguments;

import java.util.*;
import java.util.function.*;

public final class Test {

  public static List<GoalElement> getGoalElements() {
    return Collections.unmodifiableList(new LinkedList<>());
  }
  
  public static void test() {
    final boolean somethingRequired = getGoalElements().stream()//
                                                   .filter(GoalElement::isGoal)//
                                                   .map(AbstractGoal.class::cast)//
                                                   .filter(Predicate.not(AbstractGoal::isComputed)) //
                                                   .map(Goal.class::cast)//
                                                   .anyMatch(Goal::isRequired);
  }
  
}
