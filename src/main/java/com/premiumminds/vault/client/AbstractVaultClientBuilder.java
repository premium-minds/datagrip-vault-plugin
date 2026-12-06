package com.premiumminds.vault.client;

import java.nio.file.Files;
import java.nio.file.Path;

abstract class AbstractVaultClientBuilder<
        B extends AbstractVaultClientBuilder<B>> {

    protected String address;
    protected Path certificate;
    protected String namespace;
    protected VaultTokenLoader vaultTokenLoader;

    protected abstract B self();

    public B address(String address) {
        this.address = address;
        return self();
    }

    public B certificate(Path certificate) {
        this.certificate = certificate;
        return self();
    }

    public B namespace(String namespace) {
        this.namespace = namespace;
        return self();
    }

    public B tokenLoader(VaultTokenLoader vaultTokenLoader) {
        this.vaultTokenLoader = vaultTokenLoader;
        return self();
    }

    protected static Path validateCertificate(Path certificate) {
        if (!Files.exists(certificate)) {
            throw new IllegalArgumentException(
                    "Vault certificate file does not exist: " + certificate);
        }
        if (!Files.isRegularFile(certificate)) {
            throw new IllegalArgumentException(
                    "Vault certificate path is not a file: " + certificate);
        }
        return certificate;
    }

}