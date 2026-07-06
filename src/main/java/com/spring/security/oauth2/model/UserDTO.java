package com.spring.security.oauth2.model;


public class UserDTO {
    private String username;
    private String password;
    private String email;

    // Private constructor so objects are strictly created via the builder
    private UserDTO(Builder builder) {
        this.username = builder.username;
        this.password = builder.password;
        this.email = builder.email;
    }

    // Getters for the DTO
    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
    public String getEmail() {
        return email;
    }


    // Static builder method
    public static Builder builder() {
        return new Builder();
    }

    // Nested Builder Class
    public static class Builder {
        private String username;
        private String password;
        private String email;

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }



        public UserDTO build() {
            return new UserDTO(this);
        }
    }
}
