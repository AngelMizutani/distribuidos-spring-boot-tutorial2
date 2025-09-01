package com.angelica.series_filmes.controller;

import org.springframework.web.bind.annotation.RestController;

import com.angelica.series_filmes.entity.Serie;
import com.angelica.series_filmes.entity.Streaming;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;

@RestController
public class SerieController {

        @RequestMapping("/series")
        public List<Serie> listar() {
                Serie serie1 = new Serie(
                                1L,
                                "Anne with an E",
                                2017,
                                Streaming.NETFLIX);

                Serie serie2 = new Serie(
                                2L,
                                "The Gilded Age",
                                2022,
                                Streaming.HBO);

                Serie serie3 = new Serie(
                                3L,
                                "Wandinha",
                                2023,
                                Streaming.NETFLIX);

                return Arrays.asList(serie1, serie2, serie3);
        }

}
