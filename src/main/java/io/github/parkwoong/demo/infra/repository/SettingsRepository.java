package io.github.parkwoong.demo.infra.repository;

import io.github.parkwoong.demo.infra.mapper.SettingsMapper;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class SettingsRepository {

    private final SettingsMapper mapper;

    public List<Map<String, String>> getSettings() {

        return mapper.selectAllSettings();
    }
}
