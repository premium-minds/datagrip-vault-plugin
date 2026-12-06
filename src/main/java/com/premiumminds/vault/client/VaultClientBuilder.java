package com.premiumminds.vault.client;

import java.util.Optional;

final class VaultClientBuilder
        extends AbstractVaultClientBuilder<VaultClientBuilder>
        implements VaultClient.Builder {

    @Override
    protected VaultClientBuilder self() {
        return this;
    }

    @Override
    public VaultClient build() {
        if (this.address == null) {
            throw new IllegalStateException("address is null");
        }
        if (this.vaultTokenLoader == null) {
            throw new IllegalStateException("vaultTokenLoader is null");
        }

        final var certificateOpt =
                Optional.ofNullable(certificate)
                        .map(VaultClientBuilder::validateCertificate);

        return new VaultClientImpl(address,
                certificateOpt,
                Optional.ofNullable(namespace),
                vaultTokenLoader);
    }
}