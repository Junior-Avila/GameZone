package org.example.gamezone.services;

import org.example.gamezone.entities.DigitalVideogame;
import org.example.gamezone.entities.PhysicalVideogame;
import org.example.gamezone.entities.Sale;
import org.example.gamezone.entities.VideoGame;
import org.example.gamezone.repositories.VideoGameRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class VideoGameService {

    private VideoGameRepository repository;

    public VideoGameService() {
        this.repository = new VideoGameRepository();
    }

    public void addVideoGame(VideoGame game, String type) {
        if (game.getTitle() == null || game.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede ser nulo o vacío.");
        }
        if (game.getPrice() <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0.");
        }
        if (game.getStock() < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        if (repository.findByTitle(game.getTitle()) != null) {
            throw new IllegalArgumentException("El videojuego ya existe en el catálogo.");
        }
        repository.save(game, type);
    }

    public List<VideoGame> getAllVideoGames() {
        return repository.findAll();
    }

    public VideoGame findByTitle(String title) {
        return repository.findByTitle(title);
    }

    public List<VideoGame> findByPlatform(String platform) {
        List<VideoGame> result = new ArrayList<>();
        for (VideoGame g : repository.findAll()) {
            if (g.getPlatform().equalsIgnoreCase(platform)) {
                result.add(g);
            }
        }
        return result;
    }

    public void updateVideoGame(String title, VideoGame newGame, String type) {
        repository.update(title, newGame, type);
    }

    public void deleteVideoGame(String title) {
        repository.delete(title);
    }

    public Sale sellVideoGame(String title, int quantity) {
        VideoGame game = repository.findByTitle(title);
        if (game == null) {
            throw new IllegalArgumentException("El videojuego no existe en el catálogo.");
        }
        if (game.getStock() < quantity) {
            throw new IllegalArgumentException("Stock insuficiente.");
        }
        game.setStock(game.getStock() - quantity);
        String type = (game instanceof DigitalVideogame) ? "Digital" : "Physical";
        repository.update(title, game, type);
        double unitPrice = game.calculateFinalPrice();
        Sale sale = new Sale(UUID.randomUUID().toString(), game, quantity, unitPrice);
        repository.saveSale(sale);
        return sale;
    }

    public List<Sale> getAllSales() {
        return repository.findAllSales();
    }
}