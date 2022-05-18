package com.murat.tp.data;

import com.murat.tp.api.models.User;
import net.datafaker.Faker;

import java.util.UUID;

public final class UserFactory {
    private static final Faker FAKER = new Faker();

    private UserFactory() {
    }

    public static User randomUser() {
        String firstName = FAKER.name().firstName();
        String lastName = FAKER.name().lastName();
        String uniqueSuffix = UUID.randomUUID().toString().substring(0, 8);

        return User.builder()
                .name(firstName + " " + lastName)
                .email("tp." + uniqueSuffix + "@example.com")
                .password("Pass!" + uniqueSuffix)
                .title("Mr")
                .birthDate(String.valueOf(FAKER.number().numberBetween(1, 28)))
                .birthMonth(String.valueOf(FAKER.number().numberBetween(1, 12)))
                .birthYear(String.valueOf(FAKER.number().numberBetween(1975, 2000)))
                .firstName(firstName)
                .lastName(lastName)
                .company(FAKER.company().name())
                .address1(FAKER.address().streetAddress())
                .address2(FAKER.address().secondaryAddress())
                .country("United States")
                .state(FAKER.address().state())
                .city(FAKER.address().city())
                .zipcode(FAKER.address().zipCode())
                .mobileNumber(FAKER.phoneNumber().cellPhone())
                .build();
    }
}
