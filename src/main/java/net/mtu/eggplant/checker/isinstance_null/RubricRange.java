package net.mtu.eggplant.checker.isinstance_null;

import java.io.Serializable;

public class RubricRange implements Serializable {


  public RubricRange(final String title) {
    mTitle = title;
    mShortDescription = "";
  }

  private String mTitle;

  public String getTitle() {
    return mTitle;
  }

  private String mShortDescription;

  public String getShortDescription() {
    return mShortDescription;
  }

}
