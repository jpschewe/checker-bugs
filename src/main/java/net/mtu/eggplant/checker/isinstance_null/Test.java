package net.mtu.eggplant.checker.isinstance_null;

import java.util.*;

public class Test {

  private static Optional<String> findRangeShortDescriptionWithTitle(final String title,
                                                                     final Goal goal) {
    return goal.getRubric().stream().filter(r -> title.equals(r.getTitle())).map(RubricRange::getShortDescription)
               .findFirst();
  }

  public static List<AbstractGoal> getAllGoals() {
    return new LinkedList<>();
  }

  private static boolean allShortDescriptionsSame(final String title) {
    return getAllGoals().stream()//
                        .filter(Goal.class::isInstance)// filters out nulls as they are not an instance of any type
                        .map(Goal.class::cast)//
                        .map(g -> findRangeShortDescriptionWithTitle(title, g))//
                        .filter(Optional::isPresent) //
                        .map(Optional::get) //
                        .distinct()//
                        .count() <= 1;
  }

}
