package API;

import POJO.ResponseCRUDDisk;
import POJO.ResponseErrorDisk;
import POJO.ResponseSuccessDisk;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

import static io.restassured.RestAssured.given;
import static org.apache.http.params.CoreConnectionPNames.CONNECTION_TIMEOUT;


@Feature("YandexDisk")
@Story("API Тесты ")
@Execution(ExecutionMode.CONCURRENT)
public class DiskTest {
    //    private Specifications specifications = new Specifications();
    private final static String URL = "https://cloud-api.yandex.net/v1/disk/resources";
    private final static String URL_COPY = "https://cloud-api.yandex.net/v1/disk/resources/copy";
    private final static String APIKEY_NAME = "Authorization";
    private final static String PARAM_PATH_NAME = "path";
    private final static String APIKEY_VALUE = "y0__xDs7P6gBhjKpz0ghuS5nRYVQJKPp2qMCIQO0mBoFZ2iot0Sxg";
    private final static String FOLDER_PATH = "/app";
    private final static String UNCORRECTED_FOLDER_PATH = "/apppppp";
    private final static String CREATE_FOLDER_PATH = "/app/folderSuccess";
    private final static String CREATE_FOLDER_TO_DELETE_PATH = "/app/folderDelete";

    @BeforeAll
    public static void setUp() {
        Specifications.installSpecification(Specifications.requestSpec(URL, APIKEY_NAME, APIKEY_VALUE));
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка удаления папки с правильными данными")
    public void testSuccess204DeleteFolder() {
        createFolder(PARAM_PATH_NAME, CREATE_FOLDER_TO_DELETE_PATH);
        deleteFile(CREATE_FOLDER_TO_DELETE_PATH)
                .then()
                .log().all()
                .statusCode(204);
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка удаления папки с неправильным токеном")
    public void testUnsuccess401DeleteFolder() {
        createFolder(PARAM_PATH_NAME, CREATE_FOLDER_TO_DELETE_PATH + "401");
        given()
                .header(APIKEY_NAME, APIKEY_VALUE + "123")
                .param("path", CREATE_FOLDER_TO_DELETE_PATH + "401")
                .when()
                .delete()
                .then()
                .log().all()
                .statusCode(401)
                .extract().as(ResponseErrorDisk.class);
        deleteFile(CREATE_FOLDER_TO_DELETE_PATH + "401");
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка удаления папки с неправильным path")
    public void testUnsuccess404DeleteFolder() {
        createFolder(PARAM_PATH_NAME, CREATE_FOLDER_TO_DELETE_PATH + "404");
        given()
                .header(APIKEY_NAME, APIKEY_VALUE)
                .param("path", CREATE_FOLDER_TO_DELETE_PATH + "uncorrected")
                .when()
                .delete()
                .then()
                .log().all()
                .statusCode(404)
                .extract().as(ResponseErrorDisk.class);
        deleteFile(CREATE_FOLDER_TO_DELETE_PATH + "404");
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка правильной ручки Get")
    public void testGet() {
        given()
                .header(APIKEY_NAME, APIKEY_VALUE)
                .param("path", FOLDER_PATH)
                .when()
                .get()
                .then().log().all()
                .statusCode(200)
                .extract().as(ResponseSuccessDisk.class);
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка ручки Get с неправильным адресом")
    public void testUnsuccessGet404() {
        given()

                .header(APIKEY_NAME, APIKEY_VALUE)
                .param("path", UNCORRECTED_FOLDER_PATH)
                .when()
                .get()
                .then().log().all()
                .statusCode(404)
                .extract().as(ResponseErrorDisk.class);
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка ручки Get с неправильным название параметра")
    public void testUnsuccess400Get() {
        given()
                .header(APIKEY_NAME, APIKEY_VALUE)
                .param("pafh", UNCORRECTED_FOLDER_PATH)
                .when()
                .get()
                .then().log().all()
                .statusCode(400)
                .extract().as(ResponseErrorDisk.class);
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка ручки Get с неправильным токеном авторизации")
    public void testUnsuccess401Get() {
        given()
                .header(APIKEY_NAME, APIKEY_VALUE + "123")
                .param("path", FOLDER_PATH)
                .when()
                .get()
                .then().log().all()
                .statusCode(401)
                .extract().as(ResponseErrorDisk.class);
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка создания папки с правильными данными")
    public void testSuccess201CreateFolder() {
        createFolder(PARAM_PATH_NAME, CREATE_FOLDER_PATH)
                .then()
                .log().all()
                .statusCode(201)
                .extract().as(ResponseCRUDDisk.class);

        deleteFile(CREATE_FOLDER_PATH);
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка создания папки с неправильным название параметра")
    public void testUnsuccess400CreateFolder() {
        createFolder("Uncorrected", CREATE_FOLDER_PATH)
                .then()
                .log().all()
                .statusCode(400)
                .extract().as(ResponseErrorDisk.class);
        deleteFile(CREATE_FOLDER_PATH);
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка копирование папки с правильными данными")
    public void testSuccess201CreateCopy() {
        createFolder(PARAM_PATH_NAME, CREATE_FOLDER_PATH + "Create201");
        given()
                .baseUri(URL_COPY)
                .header(APIKEY_NAME, APIKEY_VALUE)
                .param(PARAM_PATH_NAME, CREATE_FOLDER_PATH + "NewCreate201")
                .param("from",CREATE_FOLDER_PATH + "Create201")
//                .param(PARAM_PATH_NAME, CREATE_FOLDER_PATH + "NewCreate201")
                .when()
                .post()
                .then().log().all()
                .statusCode(201)
                .extract().as(ResponseCRUDDisk.class);

        deleteFile(CREATE_FOLDER_PATH + "Create201");
        deleteFile(CREATE_FOLDER_PATH + "NewCreate201");
    }


    public Response createFolder(String param, String path) {
        return given()
                .header(APIKEY_NAME, APIKEY_VALUE)
                .param(param, path)
                .when()
                .put();
    }

    public Response deleteFile(String path) {
        return given()
                .header(APIKEY_NAME, APIKEY_VALUE)
                .param("path", path)
                .when()
                .delete();
    }


}
