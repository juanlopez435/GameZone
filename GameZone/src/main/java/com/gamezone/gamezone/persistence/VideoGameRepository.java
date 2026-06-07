package com.gamezone.gamezone.persistence;

import com.gamezone.gamezone.model.VideoGame;

import java.util.ArrayList;
import java.util.List;

public class VideoGameRepository {

    private List<VideoGame> videoGames;

    public VideoGameRepository() {
        videoGames = new ArrayList<>();
    }

    public boolean addVideoGame(VideoGame videoGame) {

        for (VideoGame game : videoGames) {
            if (game.getTitle().equalsIgnoreCase(videoGame.getTitle())) {
                return false;
            }
        }

        videoGames.add(videoGame);
        return true;
    }

    public List<VideoGame> getAllVideoGames() {
        return videoGames;
    }

    public VideoGame findByTitle(String title) {

        for (VideoGame game : videoGames) {

            if (game.getTitle().equalsIgnoreCase(title)) {
                return game;
            }
        }

        return null;
    }

    public List<VideoGame> findByPlatform(String platform) {

        List<VideoGame> results = new ArrayList<>();

        for (VideoGame game : videoGames) {

            if (game.getPlatform().equalsIgnoreCase(platform)) {
                results.add(game);
            }
        }

        return results;
    }

    public boolean deleteVideoGame(String title) {

        VideoGame game = findByTitle(title);

        if (game != null) {
            videoGames.remove(game);
            return true;
        }

        return false;
    }

    public boolean updateVideoGame(String title, VideoGame newGame) {

        for (int i = 0; i < videoGames.size(); i++) {

            if (videoGames.get(i).getTitle().equalsIgnoreCase(title)) {
                videoGames.set(i, newGame);
                return true;
            }
        }

        return false;
    }
}