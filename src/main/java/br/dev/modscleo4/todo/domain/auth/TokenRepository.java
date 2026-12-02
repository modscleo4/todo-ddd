package br.dev.modscleo4.todo.domain.auth;

import java.util.UUID;

public interface TokenRepository {
    Token getReferenceById(UUID id);

    Token save(Token token);
}
