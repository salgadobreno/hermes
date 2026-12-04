package com.avixy.qrtoken.negocio.servico.operations;

/**
 * Source of random bytes (cryptographically secure in production, see {@link RandomProxy})
 * This is so functions with randomness can be tested
 *
 * Created on 03/02/2015
 *
 * @author Breno Salgado <breno.salgado@avixy.com>
 */
public interface RandomGenerator {
    void nextBytes(byte[] bytes);
}
