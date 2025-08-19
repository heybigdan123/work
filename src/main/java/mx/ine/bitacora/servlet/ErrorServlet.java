package mx.ine.bitacora.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import mx.ine.bitacora.model.response.ModelInformacionWS;
import mx.ine.bitacora.model.response.ModelResponse;
import mx.ine.bitacora.util.Constantes;

/**
 * Servlet que maneja los errores ocurridos al ingresar una URl no v&aacute;lida o con restricciones.
 *
 * @author Jos&eacute; Carlos Ortega Romano
 * @copyright Direcci&oacute;n de sistemas - INE
 * @since 25/01/2018
 */
public class ErrorServlet extends HttpServlet{
	
	/**
     * Elemento para la serializaci&oacute;n de los objetos gnerados por esta clase
     */
    private static final long serialVersionUID = -7033863032350630194L;

    /**
     * Elemento de generaci&oacute;n de log
     */
    private static final Log LOGGER = LogFactory.getLog(HttpServlet.class);

    /**
     * Constante que representa el salto de l&iacute;nea
     */
    private static final String SALTO_LINEA = "\n";

    /**
     * Contexto de JAXB
     */
    private static transient JAXBContext jaxbContext;

    /**
     * Funci&oacute;n que obtiene el contexto de JAXB.
     *
     * @author Jos&eacute; Carlos Ortega Romano
     * @since 25/01/2018
     */
    private static void getJaxbContext() {
        try {
            jaxbContext = JAXBContext.newInstance(ModelResponse.class);
        } catch (JAXBException ex) {
            LOGGER.error("Error al cargar el contexto de JAXB", ex);
            jaxbContext = null;
        }
    }

    /**
     * Funci&oacute;n que obtiene el formato de mensaje de error por defecto.
     *
     * @return el formato de mensaje de error.
     *
     * @author Jos&eacute; Carlos Ortega Romano
     * @since 25/01/2018
     */
    private static String obtenerMensajeGenerico(String mensajeGenerico) {
        StringBuilder sbMensajeGenerico = new StringBuilder();

        String xmlHeader = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>";

        sbMensajeGenerico.append(xmlHeader).append(SALTO_LINEA).append("<response>").append(SALTO_LINEA)
                .append("<wsrest>").append("<fecha>").append(Constantes.FECHA_VERSION).append("</fecha>")
                .append("<version>").append(Constantes.VERSION).append("</version>").append("<descripcion>")
                .append(Constantes.DESCRIPCION).append("</descripcion>").append("<actualizacion>")
                .append(Constantes.ACTUALIZACION).append("</actualizacion>").append("</wsrest>").append(SALTO_LINEA)
                .append("<code>").append(Constantes.CODIGO_500).append("</code>").append(SALTO_LINEA).append("<status>")
                .append(Constantes.ESTATUS_ERROR).append("</status>").append(SALTO_LINEA).append("<message>")
                .append(mensajeGenerico).append("</message>").append(SALTO_LINEA).append("<causa>")
                .append(Constantes.CAUSA_ERROR_WS).append("</causa>").append(SALTO_LINEA).append("</response>");

        return sbMensajeGenerico.toString();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        manejarError(request, response);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        manejarError(request, response);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void init() throws ServletException {
        super.init();
        getJaxbContext();
    }

    /**
     * Funci&oacute;n manejador de error
     *
     * @param request  un objeto {@link HttpServletRequest} que contiene la solicitud de que el cliente haya hecho al
     *                 servlet.
     * @param response un objeto {@link HttpServletResponse} que contiene la respuesta del servlet que env&iacute;a al
     *                 cliente.
     *
     * @author Jos&eacute; Carlos Ortega Romano
     * @since 25/01/2018
     */
    private void manejarError(HttpServletRequest request, HttpServletResponse response) {
        try {
            Throwable throwable = (Throwable) request.getAttribute("javax.servlet.error.exception");

            //response.setContentType("text/xml");
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");

            PrintWriter out = response.getWriter();

            String mensajeExcepcion;
            if (jaxbContext != null) {
                ModelResponse responseWS = new ModelResponse();
                responseWS.setWsrest(new ModelInformacionWS());
                responseWS.setCode(Constantes.CODIGO_500);
                responseWS.setStatus(Constantes.ESTATUS_ERROR);
                responseWS.setMessage(Constantes.MSG_ERROR_SERVLET);
                responseWS.setCausa(Constantes.CAUSA_ERROR_WS);

                Marshaller marshaller = jaxbContext.createMarshaller();
                marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
                final Writer writer = new StringWriter();

                marshaller.marshal(responseWS, writer);
                mensajeExcepcion = writer.toString();
            } else {
                mensajeExcepcion = obtenerMensajeGenerico(Constantes.MSG_ERROR_SERVLET);
            }

            out.println(mensajeExcepcion);
            out.flush();
            out.close();

            LOGGER.error("Error Web Service " + throwable.getMessage());
        } catch (Exception ex) {
            LOGGER.error("Error Web Service " + ex.getMessage(), ex);
        }
    }
    
}
