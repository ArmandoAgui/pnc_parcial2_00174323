package sv.edu.uca.plantillabase1.controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import sv.edu.uca.plantillabase1.common.utils.ResponseBuilder;
import sv.edu.uca.plantillabase1.domain.dto.request.CreateMagicArticleRequest;
import sv.edu.uca.plantillabase1.domain.dto.request.UpdateMagicArticlePriceRequest;
import sv.edu.uca.plantillabase1.domain.dto.request.UpdateMagicArticleRequest;
import sv.edu.uca.plantillabase1.domain.dto.response.GeneralResponse;
import sv.edu.uca.plantillabase1.domain.entities.MagicArticleType;
import sv.edu.uca.plantillabase1.services.MagicArticleService;

@RestController
@RequestMapping("/artefacts")
@RequiredArgsConstructor
public class MagicArticleController {

    private final MagicArticleService magicArticleService;
    private final ResponseBuilder responseBuilder;

    @PostMapping
    public ResponseEntity<GeneralResponse> create(
            @Valid @RequestBody CreateMagicArticleRequest request,
            HttpServletRequest servletRequest
    ) {
        return responseBuilder.buildResponse(
                servletRequest.getRequestURI(),
                "Magic article created successfully",
                HttpStatus.CREATED,
                magicArticleService.create(request)
        );
    }

    @GetMapping
    public ResponseEntity<GeneralResponse> findAll(
            @RequestParam(required = false) MagicArticleType category,
            @RequestParam(required = false) Long providerId,
            @RequestParam(required = false) BigDecimal maxPrice,
            HttpServletRequest servletRequest
    ) {
        return responseBuilder.buildResponse(
                servletRequest.getRequestURI(),
                "Magic articles retrieved successfully",
                HttpStatus.OK,
                magicArticleService.findAll(category, providerId, maxPrice)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneralResponse> findById(
            @PathVariable Long id,
            HttpServletRequest servletRequest
    ) {
        return responseBuilder.buildResponse(
                servletRequest.getRequestURI(),
                "Magic article retrieved successfully",
                HttpStatus.OK,
                magicArticleService.findById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneralResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateMagicArticleRequest request,
            HttpServletRequest servletRequest
    ) {
        return responseBuilder.buildResponse(
                servletRequest.getRequestURI(),
                "Magic article updated successfully",
                HttpStatus.OK,
                magicArticleService.update(id, request)
        );
    }

    @PatchMapping("/{id}/price")
    public ResponseEntity<GeneralResponse> updatePrice(
            @PathVariable Long id,
            @Valid @RequestBody UpdateMagicArticlePriceRequest request,
            HttpServletRequest servletRequest
    ) {
        return responseBuilder.buildResponse(
                servletRequest.getRequestURI(),
                "Magic article price updated successfully",
                HttpStatus.OK,
                magicArticleService.updatePrice(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        magicArticleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
