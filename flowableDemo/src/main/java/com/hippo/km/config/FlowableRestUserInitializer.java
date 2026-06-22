package com.hippo.km.config;

import org.flowable.idm.api.IdmIdentityService;
import org.flowable.idm.api.Privilege;
import org.flowable.idm.api.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Creates a Flowable user that the external monitoring UI (flowable-ui Admin app)
 * uses to authenticate against this application's REST API (/process-api/**).
 *
 * <p>The Flowable Spring Boot REST starter secures the REST API with HTTP Basic
 * backed by the IDM identity service, so at least one user must exist. The
 * {@code access-rest-api} privilege is the privilege Flowable's REST security
 * expects, granted here so the same user works regardless of how the filter
 * chain is configured.
 */
@Configuration
public class FlowableRestUserInitializer {

    private static final String REST_USER = "admin";
    private static final String REST_PASSWORD = "test";
    private static final String ACCESS_REST_API = "access-rest-api";

    @Bean
    public CommandLineRunner initRestApiUser(IdmIdentityService idmIdentityService) {
        return args -> {
            User user = idmIdentityService.createUserQuery().userId(REST_USER).singleResult();
            if (user == null) {
                user = idmIdentityService.newUser(REST_USER);
                user.setPassword(REST_PASSWORD);
                user.setFirstName("Flowable");
                user.setLastName("Administrator");
                idmIdentityService.saveUser(user);
            }

            Privilege privilege = idmIdentityService.createPrivilegeQuery()
                    .privilegeName(ACCESS_REST_API).singleResult();
            if (privilege == null) {
                privilege = idmIdentityService.createPrivilege(ACCESS_REST_API);
            }

            boolean alreadyMapped = !idmIdentityService.createPrivilegeQuery()
                    .privilegeName(ACCESS_REST_API)
                    .userId(REST_USER)
                    .list()
                    .isEmpty();
            if (!alreadyMapped) {
                idmIdentityService.addUserPrivilegeMapping(privilege.getId(), REST_USER);
            }
        };
    }
}
