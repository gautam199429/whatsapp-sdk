# WhatsAppMessagingApi

All URIs are relative to *http://localhost:8070*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**receivedWebHookPOST**](WhatsAppMessagingApi.md#receivedWebHookPOST) | **POST** /api/v1.0/messages/webhook | Receive WhatsApp Webhook Events |
| [**sendWhatsAppMessages**](WhatsAppMessagingApi.md#sendWhatsAppMessages) | **POST** /api/v1.0/messages/send/message | Send WhatsApp Message |
| [**webHookGET**](WhatsAppMessagingApi.md#webHookGET) | **GET** /api/v1.0/messages/webhook | WhatsApp Webhook Verification |



## receivedWebHookPOST

> ModelAPIResponse receivedWebHookPOST(body)

Receive WhatsApp Webhook Events

Endpoint to receive webhook events from WhatsApp. Accepts and acknowledges incoming webhook POST requests.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.models.*;
import org.openapitools.client.api.WhatsAppMessagingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8070");

        WhatsAppMessagingApi apiInstance = new WhatsAppMessagingApi(defaultClient);
        Object body = null; // Object | 
        try {
            ModelAPIResponse result = apiInstance.receivedWebHookPOST(body);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppMessagingApi#receivedWebHookPOST");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **body** | **Object**|  | |

### Return type

[**ModelAPIResponse**](ModelAPIResponse.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: */*


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## sendWhatsAppMessages

> ModelAPIResponse sendWhatsAppMessages(X_AUTH_TOKEN, apIMessageRequestBody)

Send WhatsApp Message

Send a message via WhatsApp to the specified recipient.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.models.*;
import org.openapitools.client.api.WhatsAppMessagingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8070");

        WhatsAppMessagingApi apiInstance = new WhatsAppMessagingApi(defaultClient);
        Object X_AUTH_TOKEN = null; // Object | 
        APIMessageRequestBody apIMessageRequestBody = new APIMessageRequestBody(); // APIMessageRequestBody | 
        try {
            ModelAPIResponse result = apiInstance.sendWhatsAppMessages(X_AUTH_TOKEN, apIMessageRequestBody);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppMessagingApi#sendWhatsAppMessages");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **X_AUTH_TOKEN** | [**Object**](.md)|  | |
| **apIMessageRequestBody** | [**APIMessageRequestBody**](APIMessageRequestBody.md)|  | |

### Return type

[**ModelAPIResponse**](ModelAPIResponse.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## webHookGET

> Object webHookGET(hubMode, hubChallenge, hubVerifyToken)

WhatsApp Webhook Verification

Endpoint for WhatsApp webhook verification. Responds with the challenge parameter if the verify token matches.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.models.*;
import org.openapitools.client.api.WhatsAppMessagingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8070");

        WhatsAppMessagingApi apiInstance = new WhatsAppMessagingApi(defaultClient);
        Object hubMode = null; // Object | 
        Object hubChallenge = null; // Object | 
        Object hubVerifyToken = null; // Object | 
        try {
            Object result = apiInstance.webHookGET(hubMode, hubChallenge, hubVerifyToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppMessagingApi#webHookGET");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **hubMode** | [**Object**](.md)|  | |
| **hubChallenge** | [**Object**](.md)|  | |
| **hubVerifyToken** | [**Object**](.md)|  | |

### Return type

**Object**

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: */*


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |

