package com.murat.tp.unit;

import com.murat.tp.api.models.User;
import com.murat.tp.data.UserFactory;
import org.testng.annotations.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class UserFactoryTest {
    @Test
    public void randomUserPopulatesAllFieldsAndFormParams() {
        User first = UserFactory.randomUser();
        User second = UserFactory.randomUser();

        assertThat(first.getEmail()).isNotBlank().isNotEqualTo(second.getEmail());
        assertThat(first.getPassword()).isNotBlank();
        assertThat(first.getFirstName()).isNotBlank();
        assertThat(first.getLastName()).isNotBlank();
        assertThat(first.getCountry()).isEqualTo("United States");

        Map<String, String> formParams = first.toFormParams();
        assertThat(formParams)
                .containsEntry("email", first.getEmail())
                .containsEntry("password", first.getPassword())
                .containsEntry("firstname", first.getFirstName())
                .containsEntry("lastname", first.getLastName())
                .containsEntry("birth_date", first.getBirthDate())
                .containsEntry("birth_month", first.getBirthMonth())
                .containsEntry("birth_year", first.getBirthYear())
                .containsEntry("mobile_number", first.getMobileNumber())
                .hasSize(17);
    }
}
