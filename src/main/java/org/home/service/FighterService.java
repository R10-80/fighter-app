package org.home.service;

import io.kubernetes.client.openapi.ApiClient;
import io.kubernetes.client.openapi.ApiException;
import io.kubernetes.client.openapi.Configuration;
import io.kubernetes.client.openapi.apis.CoreV1Api;
import io.kubernetes.client.openapi.models.V1PodList;
import io.kubernetes.client.util.Config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class FighterService {

    private static final Logger log = LoggerFactory.getLogger(FighterService.class);

    public String getK8PodDetails() throws IOException, ApiException {

        log.info("Fetching pod details from Kubernetes cluster...");

        ApiClient client = Config.defaultClient();
        Configuration.setDefaultApiClient(client);

        CoreV1Api api = new CoreV1Api();

        // List all pods across all namespaces
        V1PodList list = api.listPodForAllNamespaces().execute();

        return "Pod Names => " + String.join(", ",
                list.getItems().stream().map(pod -> {
                    assert pod.getMetadata() != null;
                    return pod.getMetadata().getName();
                }).toArray(String[]::new));
    }
}
