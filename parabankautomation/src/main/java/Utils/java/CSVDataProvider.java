package Utils.java;

import org.testng.annotations.DataProvider;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CSVDataProvider {

    @DataProvider(name = "transferFundsData")
    public Object[][] getTransferFundsData() {
        String filePath = "src/test/resources/testdata/transferFunds.csv";
        List<Object[]> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                if (isFirstLine) { // skip header
                    isFirstLine = false;
                    continue;
                }
                String[] fields = line.split(",");
                data.add(fields);
            }
        } catch (IOException e) {
            throw new RuntimeException("⚠️ Error reading CSV file: " + filePath, e);
        }

        return data.toArray(new Object[0][]);
    }
}

