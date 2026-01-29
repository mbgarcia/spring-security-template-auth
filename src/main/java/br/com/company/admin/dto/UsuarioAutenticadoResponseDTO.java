package br.com.company.admin.dto;

public class UsuarioAutenticadoResponseDTO {
    private String token;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String token;

        public Builder token(String token) {
            this.token = token;
            return this;
        }
        public UsuarioAutenticadoResponseDTO build() {
            UsuarioAutenticadoResponseDTO dto = new UsuarioAutenticadoResponseDTO();
            dto.setToken(this.token);
            return dto;
        }
    }
}
