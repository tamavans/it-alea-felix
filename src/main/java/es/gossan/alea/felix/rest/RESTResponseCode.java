package es.gossan.alea.felix.rest;

public enum RESTResponseCode {
    R200(200, "OK", "Respuesta estándar para peticiones correctas."),

    R201(201, "CREATED", "La petición ha sido completada y ha resultado en la creación de un nuevo recurso."),

    R204(204, "NOCONTENT", "Sin contenido"),

    R304(304, "Not modified", "No se han producido cambios"),

    R400(400, "BADREQUEST",
            "Ocurre normalmente cuando no se proporciona un parámetro obligatorio o bien cuando el formato de algún parámetro no es el correcto."),

    R401(401, "UNAUTHORIZED", "Las credenciales no son correctas o la autenticación no ha sido provista."),

    R403(403, "FORBIDDEN", "Acceso restringido"),

    R404(404, "NOTFOUND", "Recurso no encontrado."),

    R405(405, "NOTALLOWED", "Una petición fue hecha a una URI utilizando un método de solicitud no soportado por dicha URI; "),

    R406(406, "NOTACCEPTABLE", "El servidor no es capaz de devolver los datos en ninguno de los formatos aceptados por el cliente"),

    R409(409, "CONFLICT", "Indica que la solicitud no pudo ser procesada debido a un conflicto con el estado actual del recurso."),

    R415(415, "UNSUPPORTED",
            "MEDIATYPE El mediatype de la petición no está soportado. Añade la cabecera 'Contenttype:application/json' y vuelve a intentarlo."),

    R500(500, "INTERNALERROR", "Algo fue mal en el servidor de FELIX"),

    R502(502, "INTERNALERROR", "Algo fue mal en el servidor de FELIX"),

    R503(503, "INTERNALERROR", "Algo fue mal en el servidor de FELIX"),

    R504(504, "INTERNALERROR", "Algo fue mal en el servidor de FELIX"),

    R_DESCONOCIDO(-1, "Error desconocido", "Algo fue mal en la comunicación con Felix");

    private int code;
    private String token;
    private String message;

    private RESTResponseCode(int code, String token, String message) {
        this.code = code;
        this.token = token;
        this.message = message;
    }

    public static RESTResponseCode inverse(int error) {
        for (RESTResponseCode item : RESTResponseCode.values()) {
            if (item.code == error) {
                return item;
            }
        }
        return R_DESCONOCIDO;
    }

    /**
     * @return the code
     */
    public int getCode() {
        return code;
    }

    /**
     * @return the token
     */
    public String getToken() {
        return token;
    }

    /**
     * @return the message
     */
    public String getMessage() {
        return message;
    }

}
