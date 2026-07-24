package dev.alpomar.italygov;

import dev.alpomar.italygov.config.Config;
import dev.alpomar.italygov.core.FileManager;
import dev.alpomar.italygov.core.HtmlParser;
import dev.alpomar.italygov.core.SiteDownloader;
import dev.alpomar.italygov.model.Entity;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {

        if (Config.DOWNLOAD_FINANCIALS) {
            SiteDownloader downloader = new SiteDownloader();

            for (Entity entity : Config.ENTITIES) {
                String code = entity.getCode();
                String name = entity.getName();
                String type = entity.getType();

                for (int year = Config.START_YEAR; year <= Config.END_YEAR; year++) {
                    String url = String.format(Config.URL_FINANCIALS, code, year, type);

                    // %s = name, %s = type, %s = code, %d = year
                    String filename = String.format(Config.HTML_FILENAME_PATTERN, name, type, code, year);
                    String canonicalPath = Config.DIR_FINANCIALS + File.separator + filename;

                    String content = downloader.getSourceCode(url);

                    downloader.saveToFile(content, canonicalPath);

                    try {
                        int delay = 1000 + new Random().nextInt(2000);
                        TimeUnit.MILLISECONDS.sleep(delay);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        if (Config.DOWNLOAD_BALANCE_CITY) {
            SiteDownloader downloader = new SiteDownloader();

            for (Entity entity : Config.ENTITIES) {
                String code = entity.getCode();
                String name = entity.getName();
                String type = entity.getType();

                for (int year = Config.START_YEAR; year <= Config.END_YEAR; year++) {
                    String url = String.format(Config.URL_BALANCE_CITY, code, year);

                    // %s = name, %s = type, %s = code, %d = year
                    String filename = String.format(Config.HTML_FILENAME_PATTERN, name, type, code, year);
                    String canonicalPath = Config.DIR_BALANCE_CITY + File.separator + filename;

                    String content = downloader.getSourceCode(url);

                    downloader.saveToFile(content, canonicalPath);

                    try {
                        int delay = 1000 + new Random().nextInt(2000);
                        TimeUnit.MILLISECONDS.sleep(delay);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        if (Config.DOWNLOAD_BALANCE_PROVINCE){
            SiteDownloader downloader = new SiteDownloader();

            // Filter only entities of type "AP" (which are provinces)
            List<Entity> apEntities = Config.ENTITIES.stream()
                    .filter(e -> "AP".equals(e.getType()))
                    .toList();

            for (Entity entity : apEntities) {
                String code = entity.getCode();
                String name = entity.getName();
                String type = entity.getType();

                for (int year = Config.START_YEAR; year <= Config.END_YEAR; year++) {
                    String url = String.format(Config.URL_BALANCE_PROVINCE, code, year);

                    // %s = name, %s = type, %s = code, %d = year
                    String filename = String.format(Config.HTML_FILENAME_PATTERN, name, type, code, year);
                    String canonicalPath = Config.DIR_BALANCE_PROVINCE + File.separator + filename;

                    System.out.println("Downloading: " + name + " - " + year + " from URL: " + url);

                    String content = downloader.getSourceCode(url);

                    downloader.saveToFile(content, canonicalPath);

                    try {
                        int delay = 1000 + new Random().nextInt(2000);
                        TimeUnit.MILLISECONDS.sleep(delay);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        Thread.currentThread().interrupt();
                    }
                }
            }

        }

        if (Config.TRANSFORM_FINANCIALS) {
            HtmlParser extractor = new HtmlParser();

            for (File file : FileManager.getFiles(Config.DIR_FINANCIALS)) {

                String[] parts = file.getName().split("_");

                String name = parts[0];
                String type = parts[1];
                String code = parts[2];
                String year = parts[3].replace(".html", "");

                try {
                    String fileContent = Files.readString(Paths.get(file.getAbsolutePath()));

                    // Extract "Valore Ente" from row "Intervento Erariale (m.p.c.)"
                    String totalRevenue = extractor.getTableCellByName("Valore Ente", "Intervento Erariale (m.p.c.)", fileContent);
                    FileWriter writer = new FileWriter(Config.OUTPUT_DIR + "financials_valore_ente.csv", true);
                    writer.write("%s;%s;%s;%s;%s\n".formatted(name, type, code, year, totalRevenue));
                    writer.close();

                    // Extract "Diff.% Ente/Naz." from row "Intervento Erariale (m.p.c.)"
                    String difference = extractor.getTableCellByName("Diff.% Ente/Naz.", "Intervento Erariale (m.p.c.)", fileContent);
                    writer = new FileWriter(Config.OUTPUT_DIR + "financials_diff_ente_naz.csv", true);
                    writer.write("%s;%s;%s;%s;%s\n".formatted(name, type, code, year, difference));
                    writer.close();

                } catch (Exception e) {
                    System.out.println("Error processing file: " + file.getName());
                }
            }
        }

        if (Config.TRANSFORM_BALANCE_CITY) {
            HtmlParser extractor = new HtmlParser();

            for (File file : FileManager.getFiles(Config.DIR_BALANCE_CITY)) {

                String[] parts = file.getName().split("_");

                String name = parts[0];
                String type = parts[1];
                String code = parts[2];
                String year = parts[3].replace(".html", "");

                try {
                    String fileContent = Files.readString(Paths.get(file.getAbsolutePath()));

                    // Extract "Gestione/Totale" from row "9 - Avanzo (+) o Disavanzo (-) = (6+7-8)"
                    String totalRevenue = extractor.getTableCellByPosition(1, 9, 3, fileContent);

                    if (totalRevenue == null) {
                        System.out.println("Error processing file: " + file.getName());
                    }

                    FileWriter writer = new FileWriter(Config.OUTPUT_DIR + "balance_city.csv", true);
                    writer.write("%s;%s;%s;%s;%s\n".formatted(name, type, code, year, totalRevenue));
                    writer.close();

                } catch (Exception e) {

                }
            }
        }

        if (Config.TRANSFORM_BALANCE_PROVINCE){
            HtmlParser extractor = new HtmlParser();

            for (File file : FileManager.getFiles(Config.DIR_BALANCE_PROVINCE)) {

                String[] parts = file.getName().split("_");

                String name = parts[0];
                String type = parts[1];
                String code = parts[2];
                String year = parts[3].replace(".html", "");

                try {
                    String fileContent = Files.readString(Paths.get(file.getAbsolutePath()));

                    // Extract "Gestione/Totale" from row "9 - Avanzo (+) o Disavanzo (-) = (6+7-8)"
                    String totalRevenue = extractor.getTableCellByPosition(1, 9, 3, fileContent);

                    if (totalRevenue == null) {
                        System.out.println("Error processing file: " + file.getName());
                    }

                    FileWriter writer = new FileWriter(Config.OUTPUT_DIR + "balance_province.csv", true);
                    writer.write("%s;%s;%s;%s;%s\n".formatted(name, type, code, year, totalRevenue));
                    writer.close();

                } catch (Exception e) {

                }
            }
        }


    }
}