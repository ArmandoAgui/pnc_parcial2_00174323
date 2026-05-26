package sv.edu.uca.plantillabase1.controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import sv.edu.uca.plantillabase1.common.utils.ResponseBuilder;
import sv.edu.uca.plantillabase1.domain.dto.request.CreateMagicProviderRequest;
import sv.edu.uca.plantillabase1.domain.dto.request.UpdateMagicProviderRequest;
import sv.edu.uca.plantillabase1.domain.dto.response.GeneralResponse;
import sv.edu.uca.plantillabase1.domain.entities.MagicArticleType;
import sv.edu.uca.plantillabase1.services.MagicProviderService;

@RestController
@RequestMapping("/providers")
@RequiredArgsConstructor
public class MagicProviderController {

    private final MagicProviderService magicProviderService;
    private final ResponseBuilder responseBuilder;

    @PostMapping
    public ResponseEntity<GeneralResponse> create(
            @Valid @RequestBody CreateMagicProviderRequest request,
            HttpServletRequest servletRequest
    ) {
        return responseBuilder.buildResponse(
                servletRequest.getRequestURI(),
                "Magic provider created successfully",
                HttpStatus.CREATED,
                magicProviderService.create(request)
        );
    }

    @GetMapping
    public ResponseEntity<GeneralResponse> findAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) MagicArticleType type,
            HttpServletRequest servletRequest
    ) {
        return responseBuilder.buildResponse(
                servletRequest.getRequestURI(),
                "Magic providers retrieved successfully",
                HttpStatus.OK,
                magicProviderService.findAll(name, type)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneralResponse> findById(
            @PathVariable Long id,
            HttpServletRequest servletRequest
    ) {
        return responseBuilder.buildResponse(
                servletRequest.getRequestURI(),
                "Magic provider retrieved successfully",
                HttpStatus.OK,
                magicProviderService.findById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneralResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateMagicProviderRequest request,
            HttpServletRequest servletRequest
    ) {
        return responseBuilder.buildResponse(
                servletRequest.getRequestURI(),
                "Magic provider updated successfully",
                HttpStatus.OK,
                magicProviderService.update(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        magicProviderService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
