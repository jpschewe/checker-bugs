package net.mtu.eggplant.checker.keyfor_stream;

import java.time.LocalTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;


public final class FinalistDBRow {

  public FinalistDBRow(final LocalTime time,
                       final LocalTime endTime,
                       final Map<String, Integer> categories) {
    this.time = time;
    this.endTime = endTime;
    this.categories = Collections.unmodifiableMap(new HashMap<>(categories));
  }

  private final LocalTime time;

  private final LocalTime endTime;

  private final Map<String, Integer> categories;

}
