
package com.aquib.fintest.reporting;

import com.aventstack.extentreports.ExtentTest;
import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.*;

import java.util.Base64;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class CucumberExtentPlugin implements ConcurrentEventListener {

    private final Map<UUID, ExtentTest> scenarioTests =
            new ConcurrentHashMap<>();

    @Override
    public void setEventPublisher(EventPublisher publisher) {

        publisher.registerHandlerFor(
                TestCaseStarted.class,
                this::onScenarioStarted
        );

        publisher.registerHandlerFor(
                TestStepFinished.class,
                this::onStepFinished
        );

        publisher.registerHandlerFor(
                TestCaseFinished.class,
                this::onScenarioFinished
        );

        publisher.registerHandlerFor(
                EmbedEvent.class,
                this::onEmbed
        );
    }

    private void onEmbed(EmbedEvent event) {

        ExtentTest extentTest = scenarioTests.get(event.getTestCase().getId());

        if (extentTest == null) {
            return;
        }

        if (event.getMediaType() != null
                && event.getMediaType().startsWith("image/")) {

            String base64Image =
                    Base64.getEncoder().encodeToString(event.getData());

            extentTest.addScreenCaptureFromBase64String(
                    base64Image,
                    event.getName()
            );
        }
    }

    private void onScenarioStarted(TestCaseStarted event) {

        UUID scenarioId = event.getTestCase().getId();

        String scenarioName = event.getTestCase().getName();

        ExtentTest extentTest =
                ExtentReportManager.getInstance()
                        .createTest("UI - " + scenarioName);

        scenarioTests.put(scenarioId, extentTest);
    }

    private void onStepFinished(TestStepFinished event) {

        UUID scenarioId = event.getTestCase().getId();

        ExtentTest extentTest = scenarioTests.get(scenarioId);

        if (extentTest == null) {
            return;
        }

        TestStep testStep = event.getTestStep();

        if (!(testStep instanceof PickleStepTestStep)) {
            return;
        }

        String stepName =
                ((PickleStepTestStep) testStep)
                        .getStep()
                        .getText();

        Status status = event.getResult().getStatus();

        if (status == Status.PASSED) {

            extentTest.pass(stepName);

        } else if (status == Status.FAILED) {

            Throwable error = event.getResult().getError();

            if (error != null) {
                extentTest.fail(stepName);
                extentTest.fail(error);
            } else {
                extentTest.fail(stepName);
            }

        } else {

            extentTest.skip(stepName + " - " + status);
        }
    }

    private void onScenarioFinished(TestCaseFinished event) {

        UUID scenarioId = event.getTestCase().getId();

        ExtentTest extentTest = scenarioTests.remove(scenarioId);

        if (extentTest == null) {
            return;
        }

        Status status = event.getResult().getStatus();

        if (status == Status.FAILED) {

            Throwable error = event.getResult().getError();

            if (error != null) {
                extentTest.fail(error);
            }

        } else if (status == Status.SKIPPED) {
            extentTest.skip("Scenario skipped");
        }
    }
}