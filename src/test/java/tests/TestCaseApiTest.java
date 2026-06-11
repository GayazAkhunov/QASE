package tests;

import models.TestCase.Create.CreateTestCaseRequest;
import models.TestCase.Create.CreateTestCaseResponse;
import models.TestCase.Get.GetTestCaseResponse;
import org.testng.annotations.Test;

import static adapters.TestCaseAdapter.createTestCase;
import static adapters.TestCaseAdapter.getTestCase;
import static org.testng.AssertJUnit.*;

public class TestCaseApiTest {

    private final String PROJECT_CODE = "AGV";

    CreateTestCaseRequest request = CreateTestCaseRequest.builder()
            .stepsType("classic")
            .description("description")
            .preconditions("preconditions")
            .postconditions("postconditions")
            .title("title")
            .severity(5)
            .priority(1)
            .behavior(3)
            .type(2)
            .layer(3)
            .isFlaky(0)
            .automation(1)
            .status(1)
            .createdAt("11.06.2026")
            .updatedAt("11.06.2026")
            .build();

    @Test
    public void checkGetTestCase() {
        CreateTestCaseResponse createResponse = createTestCase(request, PROJECT_CODE, 200);
        GetTestCaseResponse getResponse = getTestCase(PROJECT_CODE, createResponse.result.id,
                "schema/getTestCaseSchemaResponseSuccess.json", 200);
        assertTrue(getResponse.status);
        assertNull(getResponse.result.stepsType);
        assertEquals(getResponse.result.description, request.getDescription());
        assertEquals(getResponse.result.preconditions, request.getPreconditions());
        assertEquals(getResponse.result.postconditions, request.getPostconditions());
        assertEquals(getResponse.result.title, request.getTitle());
        assertEquals(getResponse.result.severity, request.getSeverity());
        assertEquals(getResponse.result.priority, request.getPriority());
        assertEquals(getResponse.result.behavior, request.getBehavior());
        assertEquals(getResponse.result.type, request.getType());
        assertEquals(getResponse.result.layer, request.getLayer());
        assertEquals(getResponse.result.isFlaky, request.getIsFlaky());
        assertEquals(getResponse.result.automation, request.getAutomation());
        assertEquals(getResponse.result.status, request.getStatus());
        assertEquals(getResponse.result.createdAt, "2026-06-11T00:00:00+00:00");
        assertEquals(getResponse.result.updatedAt, "2026-06-11T00:00:00+00:00");
    }}