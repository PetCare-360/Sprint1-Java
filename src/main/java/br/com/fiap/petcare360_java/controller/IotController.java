package br.com.fiap.petcare360_java.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap.petcare360_java.dto.IotDataRequest;
import br.com.fiap.petcare360_java.dto.IotDataResponse;
import br.com.fiap.petcare360_java.service.IotProcessingService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/iot")
public class IotController {

	private final IotProcessingService iotProcessingService;

	public IotController(IotProcessingService iotProcessingService) {
		this.iotProcessingService = iotProcessingService;
	}

	@Operation(
			summary = "Receber dados da coleira inteligente",
			description = "Valida a telemetria enviada pelo device, verifica vínculo com pet, calcula status, salva histórico e gera alertas quando necessário.")
	@PostMapping("/data")
	public ResponseEntity<IotDataResponse> receive(@RequestBody @Valid IotDataRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(iotProcessingService.process(request));
	}
}
