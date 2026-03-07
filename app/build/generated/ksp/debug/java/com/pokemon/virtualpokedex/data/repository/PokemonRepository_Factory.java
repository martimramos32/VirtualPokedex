package com.pokemon.virtualpokedex.data.repository;

import com.pokemon.virtualpokedex.data.api.PokeApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class PokemonRepository_Factory implements Factory<PokemonRepository> {
  private final Provider<PokeApiService> apiServiceProvider;

  private PokemonRepository_Factory(Provider<PokeApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public PokemonRepository get() {
    return newInstance(apiServiceProvider.get());
  }

  public static PokemonRepository_Factory create(Provider<PokeApiService> apiServiceProvider) {
    return new PokemonRepository_Factory(apiServiceProvider);
  }

  public static PokemonRepository newInstance(PokeApiService apiService) {
    return new PokemonRepository(apiService);
  }
}
