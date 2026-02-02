package API;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Specifications {
    public  RequestSpecification requestSpec(String url){
        return new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setBaseUri(url)
                .build();
    }

    public static RequestSpecification requestSpec(String url,String headerName, String headerValue){
        return new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setBaseUri(url)
                .build();
    }

    public  ResponseSpecification responseSpecOK200(){
        return new ResponseSpecBuilder()
                .expectStatusCode(200)
                .build();
    }
    public  ResponseSpecification responseSpecOK201(){
        return new ResponseSpecBuilder()
                .expectStatusCode(201)
                .build();
    }
    public  ResponseSpecification responseSpecOK204(){
        return new ResponseSpecBuilder()
                .expectStatusCode(204)
                .build();
    }

    public  ResponseSpecification responseSpecError400(){
        return new ResponseSpecBuilder()
                .expectStatusCode(400)
                .build();
    }
    public  ResponseSpecification responseSpecError401(){
        return new ResponseSpecBuilder()
                .expectStatusCode(401)
                .build();
    }
    public  ResponseSpecification responseSpecError404(){
        return new ResponseSpecBuilder()
                .expectStatusCode(404)
                .build();
    }
    public  ResponseSpecification responseSpecEmpty(){
        return new ResponseSpecBuilder()
                .build();
    }

    public static void installSpecification(RequestSpecification request){
        RestAssured.requestSpecification = request;
//        RestAssured.responseSpecification = response;
    }

}
