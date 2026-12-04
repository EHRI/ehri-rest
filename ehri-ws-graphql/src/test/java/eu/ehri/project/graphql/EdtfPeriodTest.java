package eu.ehri.project.graphql;

import org.junit.Test;

import static eu.ehri.project.graphql.EdtfPeriod.edtf;
import static eu.ehri.project.graphql.EdtfPeriod.toPrecision;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class EdtfPeriodTest {

    @Test
    public void testInterval() {
        assertEquals("1941/1943", edtf("1941", "1943", null));
    }

    @Test
    public void testSameStartAndEnd() {
        assertEquals("1950", edtf("1950", "1950", null));
    }

    @Test
    public void testOpenEnds() {
        assertEquals("1985-03-01/", edtf("1985-03-01", null, null));
        assertEquals("/1944-03-24", edtf("", "1944-03-24", null));
    }

    @Test
    public void testPrecision() {
        assertEquals("1939/1945", edtf("1939-01-01", "1945-12-31", "year"));
        assertEquals("1944-02", edtf("1944-02-11", "1944-02-20", "month"));
        assertEquals("1944-04-01/1944-06-30", edtf("1944-04-01", "1944-06-30", "quarter"));
    }

    @Test
    public void testNoDates() {
        assertNull(edtf(null, null, "year"));
    }

    @Test
    public void testStartOrEndDate() {
        assertEquals("1939", toPrecision("1939-01-01", "year"));
        assertEquals("1944-02", toPrecision("1944-02-11", "month"));
        assertEquals("1944-04-01", toPrecision("1944-04-01", "quarter"));
        assertEquals("1944-04-01", toPrecision("1944-04-01", null));
        assertNull(toPrecision("", "year"));
        assertNull(toPrecision(null, null));
    }
}
