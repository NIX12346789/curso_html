package com.agency.LinkDomain.Middlewares;

import org.springframework.http.ResponseEntity;

public class ResponseUtils {

    public static ResponseEntity<?> success(int status, String message, Object data) {
        return ResponseEntity.status(status).body(new ResponseData(status, message, data));
    }

    public static ResponseEntity<?> error(int status, String message) {
        return ResponseEntity.status(status).body(new ResponseData(status, message, null));
    }

    // Puedes añadir más métodos según los tipos de respuesta que manejes.
    
    public static class ResponseData {
        private int status;
        private String message;
        private Object data;

        public ResponseData(int status, String message, Object data) {
            this.status = status;
            this.message = message;
            this.data = data;
        }

        public int getStatus() {
            return status;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public Object getData() {
            return data;
        }

        public void setData(Object data) {
            this.data = data;
        }
    }
}
