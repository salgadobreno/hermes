package com.avixy.qrtoken.negocio.servico.operations;

import java.security.SecureRandom;

/**
 * Default {@link RandomGenerator}, backed by a cryptographically secure {@link SecureRandom}.
 * Its output is used as key material (e.g. key-splitting components), so it must not be
 * replaced with {@link java.util.Random}.
 *
 * Created on 03/02/2015
 *
 * @author Breno Salgado <breno.salgado@avixy.com>
 */
public class RandomProxy implements RandomGenerator {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    @Override
    public void nextBytes(byte[] bytes) {
        SECURE_RANDOM.nextBytes(bytes);
    }
}
