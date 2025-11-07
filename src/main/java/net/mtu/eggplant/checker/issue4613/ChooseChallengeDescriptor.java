package net.mtu.eggplant.checker.issue4613;

import org.checkerframework.checker.initialization.qual.UnknownInitialization;

import javax.swing.JDialog;
import java.awt.Frame;

public class ChooseChallengeDescriptor extends JDialog {

  public ChooseChallengeDescriptor(final @UnknownInitialization(Frame.class) Frame owner) {
    super(owner, true);
  }
}
