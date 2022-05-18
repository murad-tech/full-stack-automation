package com.murat.tp.api;

import com.murat.tp.api.clients.BrandsClient;
import com.murat.tp.api.models.ApiResponse;
import com.murat.tp.api.models.Brand;
import com.murat.tp.base.BaseApiTest;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Brands API")
public class BrandsApiTest extends BaseApiTest {
    @Test
    public void brandsListMatchesJsonSchema() {
        String res = new BrandsClient(requestSpec).getBrandsResponse();

        verifySchema(res, "schemas/brands-schema.json");
    }

    @Test
    public void brandsListReturnsTypedBrands() {
        ApiResponse<Brand> response = new BrandsClient(requestSpec).getBrands();

        assertThat(response.getResponseCode()).isEqualTo(200);
        assertThat(response.getBrands()).isNotEmpty();
        assertThat(response.getBrands())
                .allSatisfy(brand -> {
                    assertThat(brand.getId()).isPositive();
                    assertThat(brand.getBrand()).isNotBlank();
                });
    }

    @Test
    public void putToBrandsListReturns405() {
        ApiResponse<Brand> response = new BrandsClient(requestSpec).putBrands();

        assertThat(response.getResponseCode()).isEqualTo(405);
        assertThat(response.getMessage()).contains("not supported");
    }
}
