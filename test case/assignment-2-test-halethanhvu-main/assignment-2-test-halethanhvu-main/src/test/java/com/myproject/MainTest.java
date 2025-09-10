package com.myproject;
import static org.junit.Assert.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class MainTest {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @Before
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @After
    public void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    public void testRegisterViewerWithInvalidStock() {
        StockFeeder feeder = StockFeeder.getInstance();
        feeder.registerViewer("VIC", new StockAlertView(60000, 55000));
        String expectedErrorMessage = "[WARNING] Error when registering with VIC\n";
        assertEquals(expectedErrorMessage, outContent.toString());
    }

    @Test
    public void testUnregisterViewerWithInvalidStock() {
        StockFeeder feeder = StockFeeder.getInstance();
        feeder.unregisterViewer("VIC", new StockAlertView(60000, 55000));
        String expectedErrorMessage = "[WARNING] Error when unregistering with VIC\n";
        assertEquals(expectedErrorMessage, outContent.toString());
    }

    @Test
    public void testStockAlertAboveThreshold() {
        StockAlertView stockAlertView = new StockAlertView(60000, 55000);
        StockPrice stockPrice = new StockPrice("VIC", 60500, 10, 1711360800); // Above high threshold

        stockAlertView.onUpdate(stockPrice);

        String expectedErrorMessage = "[ALERT] VIC price changed significantly to $60500.0\n";
        assertEquals(expectedErrorMessage, outContent.toString());
    }
}
