package dev.alpomar.italygov.core;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.regex.Pattern;

public class HtmlParser {

    private static int countSubstrings(String string, String substring) {
        int totalOccurences = 0;
        try {
            String escapedSub = Pattern.quote(substring);
            String[] part = string.split(escapedSub, -1); // -1 to include trailing empty strings
            totalOccurences = part.length - 1;
        } catch (Exception e) {
            return -1;
        }
        return totalOccurences;
    }

    public String getTableCellByPosition(int tableIndex, int rowIndex, int columnIndex, String htmlContent) {
        try {
            Document doc = Jsoup.parse(htmlContent);
            Elements tables = doc.select("table");
            Element table = tables.get(tableIndex);
            Elements rows = table.select("tr");
            Element row = rows.get(rowIndex);
            Elements cells = row.select("th, td");
            String cellValue = cells.get(columnIndex).text().trim();
            return cellValue;
        } catch (Exception e) {
            return null; // any error retrieving the cell
        }
    }


    // Expects a table with headers and ech row starting with a row name
    public String getTableCellByName(String columnName, String rowName, String htmlContent) {
        Document doc = Jsoup.parse(htmlContent);
        Elements tables = doc.select("table");

        // Naive validation: one table with one cell that matches columnName x rowName
        int rowCount = countSubstrings(htmlContent, rowName);
        if (rowCount < 1) {
            return null; // rowName not found in the entire HTML
        } else if (rowCount > 1) {
            throw new RuntimeException("More than one occurrence of %s found. Cannot process.".formatted(rowName));
        }

        for (Element table : tables) {
            Elements rows = table.select("tr");

            if (rows.isEmpty()) continue;

            // Find the column index in the header row
            Element headerRow = rows.get(0);
            Elements headerCells = headerRow.select("th, td");

            int coloumnIndex = -1;
            for (int i = 0; i < headerCells.size(); i++) {
                if (headerCells.get(i).text().trim().equalsIgnoreCase(columnName.trim())) {
                    coloumnIndex = i;
                    break;
                }
            }

            if (coloumnIndex == -1) continue; // Column not found in this table

            // Find the row with the rowName in the first column (or first cell)
            for (int i = 1; i < rows.size(); i++) {
                Element row = rows.get(i);
                Elements cells = row.select("th, td");

                if (!cells.isEmpty() && cells.get(0).text().trim().equalsIgnoreCase(rowName.trim())) {
                    // Ensure colIdx is within bounds
                    if (coloumnIndex < cells.size()) {
                        return cells.get(coloumnIndex).text().trim();
                    }
                }
            }
        }
        return null; // Not found in any table
    }
}
