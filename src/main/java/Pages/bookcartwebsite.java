package Pages;

import Base.ElementsInit;
import Utilities.utilities;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import java.io.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class bookcartwebsite {
    private ElementsInit ele;

    public bookcartwebsite(ElementsInit ele) {
        this.ele = ele;
    }

    @Then("validate the user navigated to {string} page of bookcart website")
    public void validateTheUserNavigatedToPageOfBookcartWebsite(String page) {
        Assert.assertEquals(ele.getDriver().getTitle(), page);
    }

    @Then("Read the {string} csv file")
    public void readTheCsvFile(String fileName_fileType) {
        String filePath = utilities.getConfig(fileName_fileType);
        List<String> lines = new ArrayList<>();
        try {
            FileInputStream fis = new FileInputStream(filePath);
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader bufferedReader = new BufferedReader(isr);
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        Map<String, List<String>> csvFileContent = new LinkedHashMap<String, List<String>>();
        String[] firstLine = lines.get(0).split(";");
        for(int i = 0; i < firstLine.length; i++){
            csvFileContent.put(firstLine[i], new ArrayList<>());
        }

        for(int i = 1; i < lines.size(); i++){
            String[] nextLine = lines.get(i).split(";");
            for (int j = 0; j < nextLine.length; j++) {

                // Get column name;;
                String columnName = firstLine[j];

                // Add value under that column
                csvFileContent.get(columnName).add(nextLine[j]);
            }

        }


        String[] BookID = new String[lines.size()];
        String[] BookName = new String[lines.size()];
        String[] BookAuthor = new String[lines.size()];
        String[] PagesRead = new String[lines.size()];
        for (int i = 0; i < lines.size(); i++) {}


        System.out.println(lines);


    }
}