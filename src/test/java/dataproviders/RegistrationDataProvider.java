package dataproviders;

import org.testng.annotations.DataProvider;
import utils.CSVDataReader;

public class RegistrationDataProvider {

    @DataProvider(name = "registrationData")
    public Object[][] getRegistrationData() {

        String filePath = "src/test/resources/testdata/registration_data.csv";
        return CSVDataReader.readCSV(filePath);
    }
}

