package com.bd.musify.dto.response;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlaylistWithSongResponse {

    private Long id;
    private String name;
    private String description;
    private String imageUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long appUserId;
    private String appUserName;
    private Integer songCount;
    private List<SongInPlayListResponse> songs;
    private Boolean isPublic;


    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SongInPlayListResponse {
        private Long songId;
        private String title;
        private String artist;
        private String songUrl;
        private Integer position; // Position in the playlist
        private String imageUrl;
        private LocalDateTime addedAt;

    }

}
