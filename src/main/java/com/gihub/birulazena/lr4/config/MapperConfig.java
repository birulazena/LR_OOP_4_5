package com.gihub.birulazena.lr4.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.dataformat.csv.CsvMapper;
import tools.jackson.dataformat.xml.XmlMapper;

@Configuration
public class MapperConfig {

    @Bean
    public XmlMapper xmlMapper() {
        return new XmlMapper();
    }

    @Bean
    public CsvMapper csvMapper() {
        return new CsvMapper();
    }

}
