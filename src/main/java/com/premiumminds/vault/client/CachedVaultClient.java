package com.premiumminds.vault.client;

import java.nio.file.Path;

public interface CachedVaultClient extends VaultClient {

    void clearAll();
    void clear(String secret, Request credentialsRequest);

    static Builder builder() {
        return new CachedVaultClientBuilder();
    }

    interface Builder extends VaultClient.Builder {

        @Override
        Builder address(String address);

        @Override
        Builder certificate(Path certificate);

        @Override
        Builder namespace(String namespace);

        @Override
        Builder tokenLoader(VaultTokenLoader vaultTokenLoader);

        @Override
        CachedVaultClient build();
    }

}