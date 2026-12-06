package com.premiumminds.vault.client;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

final class CachedVaultClientImpl implements CachedVaultClient {

    record CacheKey(String address, String secret, Request request) {
    }

    private static final Map<CacheKey, Credentials> secretsCache = new ConcurrentHashMap<>();
    private final String address;
    private final VaultClientImpl client;

    CachedVaultClientImpl(String address, VaultClientImpl client) {
        this.address = address;
        this.client = client;
    }

    @Override
    public Credentials getCredentials(String secret, Request credentialsRequest) {

        final var key = new CacheKey(address, secret, credentialsRequest);

        return secretsCache.compute(key, (k, v) -> {
            try {
                if (v != null && v.isValid()) {
                    return v;
                }
                return client.getCredentials(secret, k.request());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }

    @Override
    public void clearAll() {
        secretsCache.clear();
    }

    @Override
    public void clear(String secret, Request credentialsRequest) {
        final var key = new CacheKey(address, secret, credentialsRequest);
        secretsCache.remove(key);
    }
}
