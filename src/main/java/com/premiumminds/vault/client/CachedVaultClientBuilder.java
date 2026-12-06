package com.premiumminds.vault.client;

import java.util.Optional;

final class CachedVaultClientBuilder
        extends AbstractVaultClientBuilder<CachedVaultClientBuilder>
        implements CachedVaultClient.Builder {

    @Override
    protected CachedVaultClientBuilder self() {
        return this;
    }

    @Override
    public CachedVaultClient build() {
        if (this.address == null) {
            throw new IllegalStateException("address is null");
        }
        if (this.vaultTokenLoader == null) {
            throw new IllegalStateException("vaultTokenLoader is null");
        }

        final var certificateOpt =
                Optional.ofNullable(certificate)
                        .map(VaultClientBuilder::validateCertificate);

        final var vaultClient = new VaultClientImpl(address,
                certificateOpt,
                Optional.ofNullable(namespace),
                vaultTokenLoader);

        return new CachedVaultClientImpl(address, vaultClient);
    }
}