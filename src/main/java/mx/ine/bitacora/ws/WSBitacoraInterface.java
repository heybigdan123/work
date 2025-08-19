package mx.ine.bitacora.ws;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import mx.ine.bitacora.model.request.ModelAccModRequest;
import mx.ine.bitacora.model.request.ModelBitacoraRequest;
import mx.ine.bitacora.model.response.ModelBitacoraResponse;

@RestController
@RequestMapping(path = "/ws")
@CrossOrigin
public interface WSBitacoraInterface {

	
	@PostMapping(path = "/registraBitacora", consumes = "application/json;charset=UTF-8", produces = "application/json")
	public @ResponseBody ModelBitacoraResponse registrarBitacora (@RequestBody ModelBitacoraRequest entrada);
	
	@PostMapping(path="/registraAccMod", consumes="application/json;charset=UTF-8", produces = "application/json")
	public @ResponseBody ModelBitacoraResponse registraAccMod(@RequestBody ModelAccModRequest entrada);
	
	@GetMapping(path = "/cert", consumes = "application/json;charset=UTF-8", produces = "application/json")
	public @ResponseBody ModelBitacoraResponse getCert (@RequestBody ModelBitacoraRequest entrada);
	
	
}
