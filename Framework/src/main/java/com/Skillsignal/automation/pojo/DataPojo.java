package com.Skillsignal.automation.pojo;
import io.restassured.response.Response;

import java.util.Map;


public class DataPojo {
    private Response response;
    private Map<String, String> apiData;
    private Map<String, String> inputData;
    private Map<String, String> outputData;

    public Response getResponse() {
        return response;
    }

    public void setResponse(Response response) {
        this.response = response;
    }

    public Map<String, String> getInputData() {
        return inputData;
    }

    public void setInputData(Map<String, String> inputData) {
        this.inputData = inputData;
    }

    public Map<String, String> getOutputData() {
        return outputData;
    }

    public void setOutputData(Map<String, String> outputData) {
        this.outputData = outputData;
    }

    public Map<String, String> getApiData() {
        return apiData;
    }

    public void setApiData(Map<String, String> apiData) {
        this.apiData = apiData;
    }
}
