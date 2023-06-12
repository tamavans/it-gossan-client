package es.gossan.it.gossan.client;

import es.gossan.it.rest.client.ApiClient;
import es.gossan.it.rest.client.auth.ApiKeyAuth;
import es.gossan.it.rest.client.auth.ApiKeyAuthLocationEnum;

public class Configuration {
    private static ApiClient defaultApiClient = new ApiClient();

    private Configuration() {

    }

    /**
     * Get the default API client, which would be used when creating API instances without providing an API client.
     *
     * @return Default API client
     */
    public static ApiClient getDefaultApiClient() {
        defaultApiClient.getAuthentications().clear();
        defaultApiClient.getAuthentications().put("mykey", new ApiKeyAuth(ApiKeyAuthLocationEnum.HEADER, "Authorization"));
        defaultApiClient.setVerifyingSsl(false);
        defaultApiClient.setDebugging(true);
        defaultApiClient.setJSON(new JSON());
        return defaultApiClient;
    }

    /**
     * Set the default API client, which would be used when creating API instances without providing an API client.
     *
     * @param apiClient
     *            API client
     */
    public static void setDefaultApiClient(ApiClient apiClient) {
        defaultApiClient = apiClient;
    }
}
