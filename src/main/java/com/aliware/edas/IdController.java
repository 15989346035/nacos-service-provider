package com.aliware.edas;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exposes ID generation for consumers.
 *
 * <p>Consumer usage: {@code GET http://service-provider/id} returns a unique
 * 64-bit numeric ID as plain text, e.g. {@code 1234567890123456789}.
 *
 * @author edas
 */
@RestController
public class IdController {

    private final IdGenerator idGenerator;

    public IdController(IdGenerator idGenerator) {
        this.idGenerator = idGenerator;
    }

    @RequestMapping(value = "/id", method = RequestMethod.GET)
    public String id() {
        return String.valueOf(idGenerator.nextId());
    }
}
