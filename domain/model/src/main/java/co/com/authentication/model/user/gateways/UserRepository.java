package co.com.authentication.model.user.gateways;

import co.com.authentication.model.user.User;
import reactor.core.publisher.Mono;

public interface UserRepository {

    Mono<User> save(User user);

    Mono<User> findById(Long id);

    Mono<User> findByUserId(String userId);

    Mono<User> findByemail(String email);

    Mono<User> findByDocumentNumber(String DocumentNumber);

    Mono<Boolean> existsByEmail(String email);

    Mono<Boolean> existsByDocumentNumber(String DocumentNumber);

    Mono<Void> deleteById(Long id);
}
