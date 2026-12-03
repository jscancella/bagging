package com.github.jscancella.conformance;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BagitWarningTest {
  @Test
  public void testUS_EnglishStringIsReturned(){
    Assertions.assertEquals(BagitWarning.BAG_WITHIN_A_BAG.getReason(), "A data directory can contain anything, including another bag. However it would be better to merge the bags together.");
  }
}