/*
 * Copyright 2026 Data Archiving and Networked Services (an institute of
 * Koninklijke Nederlandse Akademie van Wetenschappen), King's College London,
 * Georg-August-Universitaet Goettingen Stiftung Oeffentlichen Rechts,
 * NIOD Institute for War, Holocaust and Genocide Studies (an institute of
 * Koninklijke Nederlandse Akademie van Wetenschappen).
 *
 * Licensed under the EUPL, Version 1.2 or – as soon they will be approved by
 * the European Commission - subsequent versions of the EUPL (the "Licence");
 * You may not use this work except in compliance with the Licence.
 * You may obtain a copy of the Licence at:
 * https://joinup.ec.europa.eu/software/page/eupl
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the Licence is distributed on an "AS IS" basis,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the Licence for the specific language governing
 * permissions and limitations under the Licence.
 */

package eu.ehri.project.graphql;

import com.google.common.base.Strings;
import eu.ehri.project.definitions.Ontology;
import eu.ehri.project.models.DatePeriod;
import eu.ehri.project.models.base.Entity;

/**
 * A date period as EDTF, cut to its precision if a year or month. Its dates are
 * assumed to be valid ISO 8601 dates.
 */
final class EdtfPeriod {

    private EdtfPeriod() {
    }

    static String of(Entity datePeriod) {
        return edtf(datePeriod.getProperty(Ontology.DATE_PERIOD_START_DATE),
                datePeriod.getProperty(Ontology.DATE_PERIOD_END_DATE),
                datePeriod.getProperty(Ontology.DATE_PERIOD_PRECISION));
    }

    static String startOf(Entity datePeriod) {
        return toPrecision(datePeriod.getProperty(Ontology.DATE_PERIOD_START_DATE),
                datePeriod.getProperty(Ontology.DATE_PERIOD_PRECISION));
    }

    static String endOf(Entity datePeriod) {
        return toPrecision(datePeriod.getProperty(Ontology.DATE_PERIOD_END_DATE),
                datePeriod.getProperty(Ontology.DATE_PERIOD_PRECISION));
    }

    /**
     * @return a date if the start and end are the same, e.g. 1943, otherwise an
     * interval, open at an unknown end, e.g. 1941/1944, 1945/ or /1944-03-24,
     * or null if there are no dates
     */
    static String edtf(String startDate, String endDate, String precision) {
        String start = toPrecision(startDate, precision), end = toPrecision(endDate, precision);
        if (start == null && end == null) return null;
        if (start != null && start.equals(end)) return start;
        return Strings.nullToEmpty(start) + "/" + Strings.nullToEmpty(end);
    }

    /**
     * @return a date as EDTF, cut to its precision if a year or month, e.g. 1943
     * for 1943-01-01 with a precision of year, or null if there is no date
     */
    static String toPrecision(String date, String precision) {
        if (Strings.isNullOrEmpty(date)) return null;
        int length = DatePeriod.DatePrecision.year.name().equals(precision) ? 4
                : DatePeriod.DatePrecision.month.name().equals(precision) ? 7
                : date.length();
        return date.substring(0, Math.min(length, date.length()));
    }
}
