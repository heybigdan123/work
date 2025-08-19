package mx.ine.bitacora.model.response;

import java.io.Serializable;


public class ModelResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4838667248920092565L;
	
	/**
     * Informacion de la version
     */
    private ModelInformacionWS wsrest;

    /**
     * Codigo de respuesta
     */
    private Integer code;

    /**
     * Estado
     */
    private String status;

    /***
     * Mensaje obtenido
     */
    private String message;

    /**
     * Causa de error o excepcion
     */
    private String causa;

    public ModelInformacionWS getWsrest() {
        return wsrest;
    }

    public void setWsrest(ModelInformacionWS wsrest) {
        this.wsrest = wsrest;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getCausa() {
        return causa;
    }

    public void setCausa(String causa) {
        this.causa = causa;
    }

}
