package com.bd.musify.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class PlaylistRequest {
    @NotBlank(message = "Playlist Name is required")
    @Size(max=100, message = "Playlist Name must not exceed 100 characters")
    private String name;

    @Size(max=500, message = "Description must not exceed 500 characters")
    private String description;
    private Boolean isPublic;
    private String imageUrl;
}
