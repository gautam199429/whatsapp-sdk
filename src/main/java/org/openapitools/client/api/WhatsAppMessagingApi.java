package org.openapitools.client.api;

import org.openapitools.client.ApiClient;

import org.openapitools.client.model.APIMessageRequestBody;
import org.openapitools.client.model.ModelAPIResponse;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-08-01T23:44:03.419708600+05:30[Asia/Calcutta]")
public class WhatsAppMessagingApi {
    private ApiClient apiClient;

    public WhatsAppMessagingApi() {
        this(new ApiClient());
    }

    public WhatsAppMessagingApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Receive WhatsApp Webhook Events
     * Endpoint to receive webhook events from WhatsApp. Accepts and acknowledges incoming webhook POST requests.
     * <p><b>200</b> - OK
     * @param body  (required)
     * @return ModelAPIResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ModelAPIResponse receivedWebHookPOST(Object body) throws RestClientException {
        return receivedWebHookPOSTWithHttpInfo(body).getBody();
    }

    /**
     * Receive WhatsApp Webhook Events
     * Endpoint to receive webhook events from WhatsApp. Accepts and acknowledges incoming webhook POST requests.
     * <p><b>200</b> - OK
     * @param body  (required)
     * @return ResponseEntity&lt;ModelAPIResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ModelAPIResponse> receivedWebHookPOSTWithHttpInfo(Object body) throws RestClientException {
        Object localVarPostBody = body;
        
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'body' when calling receivedWebHookPOST");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "*/*"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] {  };

        ParameterizedTypeReference<ModelAPIResponse> localReturnType = new ParameterizedTypeReference<ModelAPIResponse>() {};
        return apiClient.invokeAPI("/api/v1.0/messages/webhook", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Send WhatsApp Message
     * Send a message via WhatsApp to the specified recipient.
     * <p><b>200</b> - OK
     * @param X_AUTH_TOKEN  (required)
     * @param apIMessageRequestBody  (required)
     * @return ModelAPIResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ModelAPIResponse sendWhatsAppMessages(Object X_AUTH_TOKEN, APIMessageRequestBody apIMessageRequestBody) throws RestClientException {
        return sendWhatsAppMessagesWithHttpInfo(X_AUTH_TOKEN, apIMessageRequestBody).getBody();
    }

    /**
     * Send WhatsApp Message
     * Send a message via WhatsApp to the specified recipient.
     * <p><b>200</b> - OK
     * @param X_AUTH_TOKEN  (required)
     * @param apIMessageRequestBody  (required)
     * @return ResponseEntity&lt;ModelAPIResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ModelAPIResponse> sendWhatsAppMessagesWithHttpInfo(Object X_AUTH_TOKEN, APIMessageRequestBody apIMessageRequestBody) throws RestClientException {
        Object localVarPostBody = apIMessageRequestBody;
        
        // verify the required parameter 'X_AUTH_TOKEN' is set
        if (X_AUTH_TOKEN == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'X_AUTH_TOKEN' when calling sendWhatsAppMessages");
        }
        
        // verify the required parameter 'apIMessageRequestBody' is set
        if (apIMessageRequestBody == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'apIMessageRequestBody' when calling sendWhatsAppMessages");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        if (X_AUTH_TOKEN != null)
        localVarHeaderParams.add("X-AUTH-TOKEN", apiClient.parameterToString(X_AUTH_TOKEN));

        final String[] localVarAccepts = { 
            "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] {  };

        ParameterizedTypeReference<ModelAPIResponse> localReturnType = new ParameterizedTypeReference<ModelAPIResponse>() {};
        return apiClient.invokeAPI("/api/v1.0/messages/send/message", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * WhatsApp Webhook Verification
     * Endpoint for WhatsApp webhook verification. Responds with the challenge parameter if the verify token matches.
     * <p><b>200</b> - OK
     * @param hubMode  (required)
     * @param hubChallenge  (required)
     * @param hubVerifyToken  (required)
     * @return Object
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public Object webHookGET(Object hubMode, Object hubChallenge, Object hubVerifyToken) throws RestClientException {
        return webHookGETWithHttpInfo(hubMode, hubChallenge, hubVerifyToken).getBody();
    }

    /**
     * WhatsApp Webhook Verification
     * Endpoint for WhatsApp webhook verification. Responds with the challenge parameter if the verify token matches.
     * <p><b>200</b> - OK
     * @param hubMode  (required)
     * @param hubChallenge  (required)
     * @param hubVerifyToken  (required)
     * @return ResponseEntity&lt;Object&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Object> webHookGETWithHttpInfo(Object hubMode, Object hubChallenge, Object hubVerifyToken) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'hubMode' is set
        if (hubMode == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'hubMode' when calling webHookGET");
        }
        
        // verify the required parameter 'hubChallenge' is set
        if (hubChallenge == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'hubChallenge' when calling webHookGET");
        }
        
        // verify the required parameter 'hubVerifyToken' is set
        if (hubVerifyToken == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'hubVerifyToken' when calling webHookGET");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "hub.mode", hubMode));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "hub.challenge", hubChallenge));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "hub.verify_token", hubVerifyToken));

        final String[] localVarAccepts = { 
            "*/*"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] {  };

        ParameterizedTypeReference<Object> localReturnType = new ParameterizedTypeReference<Object>() {};
        return apiClient.invokeAPI("/api/v1.0/messages/webhook", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
