package com.qa.automation.tests;

import com.qa.automation.base.BaseTest;
import com.qa.automation.data.ApplicantDataProvider;
import com.qa.automation.driver.DriverManager;
import com.qa.automation.models.Applicant;
import com.qa.automation.pages.BugsFormPage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class BugsFormSubmissionTest extends BaseTest {

    private static final Logger LOGGER = LoggerFactory.getLogger(BugsFormSubmissionTest.class);
    private static final String EXPECTED_SUCCESS_TEXT = "Successfully registered the following information";

    @Test(
            dataProvider = "applicantData",
            dataProviderClass = ApplicantDataProvider.class,
            description = "Complete the bugs-form with applicant data and validate the success message"
    )
    public void shouldSubmitBugsFormAndDisplaySuccessMessage(Applicant applicant) {
        LOGGER.info("Submitting bugs-form for applicant: {}", applicant.email());

        BugsFormPage bugsFormPage = new BugsFormPage(DriverManager.getDriver())
                .enterFirstName(applicant.firstName())
                .enterLastName(applicant.lastName())
                .enterPhone(applicant.phone())
                .selectCountry(applicant.country())
                .enterEmail(applicant.email())
                .enterPassword(applicant.password())
                .acceptTerms(applicant.acceptTerms())
                .submit();

        assertThat(bugsFormPage.isSuccessMessageDisplayed())
                .as("Success message should be visible after submission")
                .isTrue();

        String successMessage = bugsFormPage.getSuccessMessage();
        LOGGER.info("Success message received: {}", successMessage);

        assertThat(successMessage)
                .as("Success message text should confirm a successful registration")
                .isNotBlank()
                .containsIgnoringCase(EXPECTED_SUCCESS_TEXT);
    }
}
