package net.mtu.eggplant.checker.issue4613;

import org.checkerframework.checker.initialization.qual.UnderInitialization;
import org.checkerframework.checker.initialization.qual.UnknownInitialization;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

import javax.swing.JFrame;
import javax.swing.JMenuBar;

public class SchedulerUI extends JFrame {

  private final @NotOnlyInitialized ChooseChallengeDescriptor chooseChallengeDescriptor;

  private final Object foo;

  public SchedulerUI() {
    super("base title");

    chooseChallengeDescriptor = new ChooseChallengeDescriptor(SchedulerUI.this);

    foo = new Object();

    // should be initialized to SchedulerUI
    createMenubar();
  }

  private JMenuBar createMenubar(@UnderInitialization(SchedulerUI.class) SchedulerUI this) {
    final JMenuBar menubar = new JMenuBar();

    return menubar;
  }

  
}
