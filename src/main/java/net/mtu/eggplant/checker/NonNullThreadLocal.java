package net.mtu.eggplant.checker;

import java.text.NumberFormat;

@SuppressWarnings("nullness:type.argument") // initialValue returns non-null
public final class NonNullThreadLocal extends ThreadLocal<NumberFormat> {
  @Override
  protected NumberFormat initialValue() {
    final NumberFormat format = NumberFormat.getInstance();
    // setup the number format instance to be 2 decimal places
    format.setMaximumFractionDigits(2);
    format.setMinimumFractionDigits(2);
    return format;
  }
}
