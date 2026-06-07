package com.gamezone.gamezone.service;

import com.gamezone.gamezone.model.Sale;
import com.gamezone.gamezone.model.VideoGame;
import com.gamezone.gamezone.persistence.VideoGameRepository;

import java.util.ArrayList;
import java.util.List;

public class VideoGameService {

    private VideoGameRepository repository;
    private List<Sale> sales;

    public VideoGameService() {
        repository = new VideoGameRepository();
        sales = new ArrayList<>();
    }

    public void addVideoGame(VideoGame videoGame) throws Exception {

        if (videoGame.getTitle() == null || videoGame.getTitle().trim().isEmpty()) {
            throw new Exception("El título no puede estar vacío");
        }

        if (videoGame.getPrice() <= 0) {
            throw new Exception("El precio debe ser mayor que 0");
        }

        if (videoGame.getStock() < 0) {
            throw new Exception("El stock no puede ser negativo");
        }

        boolean added = repository.addVideoGame(videoGame);

        if (!added) {
            throw new Exception("El videojuego ya existe en el catálogo");
        }
    }

    public List<VideoGame> getAllVideoGames() {
        return repository.getAllVideoGames();
    }

    public VideoGame findByTitle(String title) {
        return repository.findByTitle(title);
    }
    public List<VideoGame> findByPlatform(String platform) {
        return repository.findByPlatform(platform);
    }

    public boolean deleteVideoGame(String title) {
        return repository.deleteVideoGame(title);
    }

    public boolean updateVideoGame(String title, VideoGame newGame) {
        return repository.updateVideoGame(title, newGame);
    }

    public double sellVideoGame(String title, int quantity) throws Exception {

        VideoGame game = repository.findByTitle(title);

        if (game == null) {
            throw new Exception("El videojuego no existe");
        }

        if (game.getStock() < quantity) {
            throw new Exception("Stock insuficiente");
        }

        game.setStock(game.getStock() - quantity);

        double total = game.calculateFinalPrice() * quantity;

        sales.add(new Sale(title, quantity, total));

        return total;
    }

    public List<Sale> getSales() {
        return sales;
    }
}