package com.qa.automation.data;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qa.automation.config.ConfigReader;
import com.qa.automation.models.Applicant;
import org.testng.annotations.DataProvider;

import java.io.IOException;
import java.io.InputStream;

public class ApplicantDataProvider {

    @DataProvider(name = "applicantData")
    public static Object[][] applicantData() {
        return new Object[][]{{loadApplicant()}};
    }

    private static Applicant loadApplicant() {
        String resourcePath = ConfigReader.getInstance().getApplicantDataPath();
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        try (InputStream stream = classLoader.getResourceAsStream(resourcePath)) {
            if (stream == null) {
                throw new IllegalStateException("Applicant test data not found in classpath: " + resourcePath);
            }
            return new ObjectMapper().readValue(stream, Applicant.class);
        } catch (IOException ex) {
            throw new IllegalStateException("Failed to parse applicant test data: " + resourcePath, ex);
        }
    }
}
