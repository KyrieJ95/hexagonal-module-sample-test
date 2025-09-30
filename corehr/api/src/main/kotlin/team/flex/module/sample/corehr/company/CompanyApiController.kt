/*
 * Copyright 2024 flex Inc. - All Rights Reserved.
 */

package team.flex.module.sample.corehr.company

import io.swagger.v3.oas.annotations.Operation
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import team.flex.module.sample.corehr.company.dto.CompanyResponse

@RestController
@RequestMapping("/api/v2/corehr")
class CompanyApiController(
    private val service: CompanyLookUpService,
) {
    @GetMapping("/companies/{companyId}")
    @Operation(
        summary = "회사 조회 API",
        operationId = "getCompany",
    )
    fun getCompany(
        @PathVariable companyId: Long,
    ): CompanyResponse {
        return service.get(
            CompanyIdentity.of(companyId),
        ).let {
            CompanyResponse(
                it.companyId,
                it.name,
            )
        }
    }
}
