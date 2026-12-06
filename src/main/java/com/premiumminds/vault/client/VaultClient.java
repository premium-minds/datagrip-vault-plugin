package com.premiumminds.vault.client;

import java.nio.file.Path;

public interface VaultClient {

    Credentials getCredentials(String secret, Request credentialsRequest);

    static Builder builder() {
        return new VaultClientBuilder();
    }

    interface Builder {
        Builder address(String address);
        Builder certificate(Path certificate);
        Builder namespace(String namespace);
        Builder tokenLoader(VaultTokenLoader vaultTokenLoader);
        VaultClient build();
    }
}
