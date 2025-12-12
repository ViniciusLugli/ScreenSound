package com.alura.appmusica.app;

import com.alura.appmusica.models.Music;
import com.alura.appmusica.repository.ArtistRepository;
import com.alura.appmusica.models.Artist;
import com.alura.appmusica.models.ArtistType;
import com.alura.appmusica.service.CallGemini;

import java.util.*;

public class App {
    private static Scanner sc = new Scanner(System.in);
    private ArtistRepository artistRepository;
    private List<Artist> artistList;

    public App(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    public void showMenu() {
        var opcao = 0;
        while (opcao != 9) {
            var menu = """
                    *** Screen Sound Músicas ***
                    
                    1. Cadastrar artistas
                    2. Cadastrar músicas
                    3. Listar músicas
                    4. Buscar músicas por artistas
                    5. Pesquisar dados sobre um artista
                    
                    9. Sair
                    """;

            System.out.println(menu);
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    createArtist();
                    break;
                case 2:
                    addMusic();
                    break;
                case 3:
                    listMusics();
                    break;
                case 4:
                    findArtistMusics();
                    break;
                case 5:
                    artistInfo();
                    break;
                case 9:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        }
    }

    private void createArtist() {
        System.out.println("Digite o nome do artista: ");
        String artistName = sc.nextLine();

        System.out.println("O arstita é de qual tipo? (solo/dupla/banda)");
        String type = sc.nextLine();

        artistRepository.save(new Artist(artistName, ArtistType.fromString(type)));
    }

    private void listArtist() {
        artistList = artistRepository.findAll();
        artistList.stream().sorted(Comparator.comparing(Artist::getType)).forEach(System.out::println);
    }

    private void addMusic() {
        listArtist();
        System.out.println("Escolha uma banda acima: ");
        String artistSelected = sc.nextLine();

        Optional<Artist> artist = artistRepository.findByNameContainingIgnoreCase(artistSelected);

        if (artist.isEmpty()) {
            System.out.println("Artista não encontrado");
            return;
        }

        var artistFound = artist.get();
        List<Music> musics = new ArrayList<>();
        char option = 'A';

        while (option != 'N') {
            System.out.println("Digite o nome da música para adicionar: ");
            String musicName = sc.nextLine();
            musics.add(new Music(musicName, artistFound));

            System.out.println("Deseja adicionar mais uma musica? (S/N)");
            option = sc.next().charAt(0);
            sc.nextLine();
        }

        artistFound.setMusics(musics);
        artistRepository.save(artistFound);
    }

    private void listMusics() {
        List<Music> musics = artistRepository.listAllMusics();
        musics.stream()
                .sorted(Comparator.comparing(m -> m.getArtist().getName()))
                .forEach(System.out::println);
    }

    private void findArtistMusics() {
        System.out.println("Digite o nome do artista: ");
        String artistName = sc.nextLine();

        List<Music> musics = artistRepository.listArtistMusic(artistName);
        musics.stream().sorted(Comparator.comparing(Music::getName)).forEach(System.out::println);
    }

    private void artistInfo() {
        System.out.println("Digite o nome do artista para ter mais informações: ");
        String artist = sc.nextLine();

        String info = CallGemini.getArtistInfo(artist);
        System.out.println(info);
    }
}
