package net.mtu.eggplant.checker;

import java.util.*;
import java.util.stream.*;

import org.checkerframework.checker.initialization.qual.*;
import org.checkerframework.checker.nullness.qual.*;

public class StreamApplyNull {

  public static final class TeamScheduleInfo {

    public TeamScheduleInfo(final @Nullable String wave) {
      this.wave = wave;
    }
    
    private @Nullable String wave;
    public @Nullable String getWave() {
      return wave;
    }
  }
  
  /**
   * @return all waves in the schedule
   */
  public Collection<@Nullable String> getAllWaves(final Collection<TeamScheduleInfo> param) {
    return param.stream().map(TeamScheduleInfo::getWave).distinct().collect(Collectors.toList());
  }


}
