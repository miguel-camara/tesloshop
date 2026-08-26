package com.teslo.shop.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private String hostApi;
    private final Gcs gcs = new Gcs();

    public String getHostApi() {
        return hostApi;
    }

    public void setHostApi(String hostApi) {
        this.hostApi = hostApi;
    }

    public Gcs getGcs() {
        return gcs;
    }

    public static class Gcs {

        private String bucket = "teslo-shop";
        private String productsPrefix = "products";

        public String getBucket() {
            return bucket;
        }

        public void setBucket(String bucket) {
            this.bucket = bucket;
        }

        public String getProductsPrefix() {
            return productsPrefix;
        }

        public void setProductsPrefix(String productsPrefix) {
            this.productsPrefix = productsPrefix;
        }
    }
}
