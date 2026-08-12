package br.com.f1data.F1_DeepDive.service;

public interface IConverteDados {
    <T> T converterDados (String json, Class<T> classe);
}
