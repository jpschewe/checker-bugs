package net.mtu.eggplant.checker;

import org.checkerframework.checker.initialization.qual.UnderInitialization;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.JButton;

// https://github.com/typetools/checker-framework/issues/4579
public class LambdaInitialization {

  public LambdaInitialization() {
    final JButton button = new JButton();

    // this reports a warning about under initialization
    button.addActionListener(l -> doAction());

    // this reports no warnings
    button.addActionListener(new ListenerClass());

    // this reports a warning about under initialization
    button.addActionListener(new ActionListener() {
      public void actionPerformed(final ActionEvent e) {
        doAction();
      }
    });
  }

  private void doAction() {
    System.out.println("Action");
  }
  
  private class ListenerClass implements ActionListener {

    @Override
    public void actionPerformed(final ActionEvent e) {
      doAction();
    }
  }
  
}
