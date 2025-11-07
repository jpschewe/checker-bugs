package net.mtu.eggplant.checker.keyfor_stream;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.ResultSet;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

import java.time.LocalTime;

import org.checkerframework.checker.nullness.qual.KeyFor;

import static org.checkerframework.checker.nullness.util.NullnessUtil.castNonNull;

// https://github.com/typetools/checker-framework/issues/4668
public class KeyForStream {

  public void method(final Connection connection) throws SQLException {
    try (
         PreparedStatement getSchedule = connection.prepareStatement("SELECT category, judge_time, judge_end_time, team_number FROM finalist_schedule WHERE tournament = ? AND division = ?")) {
      getSchedule.setInt(1, 5);
      getSchedule.setString(2, "awardGroup");
    
      final Map<LocalTime, LocalTime> endTimes = new HashMap<>();
      final Map<@KeyFor("endTimes") LocalTime, Map<String, Integer>> categoryInfo = new HashMap<>();
      try (ResultSet schedule = getSchedule.executeQuery()) {
        while (schedule.next()) {
          final String categoryName = castNonNull(schedule.getString(1));
          final LocalTime judgeTime = castNonNull(schedule.getTime(2)).toLocalTime();
          final LocalTime judgeEndTime = castNonNull(schedule.getTime(3)).toLocalTime();
          final Integer teamNumber = Integer.valueOf(schedule.getInt(4));

          endTimes.put(judgeTime, judgeEndTime);
          categoryInfo.computeIfAbsent(judgeTime, k -> new HashMap<>()).put(categoryName, teamNumber);
        } // foreach result
      } // allocate ResultSet

      final List<FinalistDBRow> rows = categoryInfo.entrySet().stream() //
        .map(entry -> new FinalistDBRow(entry.getKey(),
                                        endTimes.get(entry.getKey()),
                                        entry.getValue())) //
        .collect(Collectors.toList());
    }
  }

}
