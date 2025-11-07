package net.mtu.eggplant.checker;

import java.time.LocalTime;

import org.checkerframework.checker.nullness.qual.Nullable;

public class IfElseNullable {

  private int compareLastEdited(final @Nullable LocalTime thisLastEdited, final @Nullable LocalTime otherLastEdited) {
    if(null == thisLastEdited) {
      if (null != otherLastEdited) {
        return 1;
      } else {
        return 0;
      }
    } else if (null == otherLastEdited) {
      return -1;
    } else {
      return thisLastEdited.compareTo(otherLastEdited);
    }      

    /*
    if (null != thisLastEdited
        && null == otherLastEdited) {
      return -1;
    } else if (null == thisLastEdited
               && null != otherLastEdited) {
      return 1;
    } else if (null == thisLastEdited
               && null == otherLastEdited) {
      return 0;
    } else {
      return thisLastEdited.compareTo(otherLastEdited);
    }
    */
  }

}
