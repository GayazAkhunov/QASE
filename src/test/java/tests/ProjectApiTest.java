package tests;

import io.qameta.allure.*;
import models.Project.CreateProjectRequest;
import models.Project.CreateResponse.CreateProjectResponse;
import models.Project.DeleteProjectResponse;
import models.Project.GetResponse.GetProjectResponse;
import org.testng.annotations.Test;

import static adapters.ProjectAdapter.*;
import static org.testng.Assert.*;

public class ProjectApiTest {

    CreateProjectRequest request = CreateProjectRequest.builder()
            .title("123")
            .code("AAA")
            .description("API test")
            .access("all")
            .group("GGG")
            .build();

    @Test
    public void checkCreateProject() {
        CreateProjectResponse response = createProject(request, 200);
        assertTrue(response.status);
        assertEquals(response.result.code, request.getCode());
        deleteProject(request.getCode(), 200);
    }

    @Test
    public void checkGetProject() {
        createProject(request, 200);
        GetProjectResponse response = getProject(request.getCode(),
                "schema/getProjectSchemaResponseSuccess.json", 200);
        assertTrue(response.status);
        assertEquals(response.result.code, request.getCode());
        deleteProject(request.getCode(), 200);
    }

    @Test
    public void checkDeleteProject() {
        createProject(request, 200);
        DeleteProjectResponse deleteResponse = deleteProject(request.getCode(), 200);
        assertTrue(deleteResponse.status);
        GetProjectResponse getResponse = getProject(request.getCode(),
                "schema/getProjectSchemaResponseUnsuccess.json", 404);
        assertFalse(getResponse.status);
        assertEquals(getResponse.errorMessage, "Project not found");
    }
}