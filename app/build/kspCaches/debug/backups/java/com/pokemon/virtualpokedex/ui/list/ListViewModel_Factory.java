package com.pokemon.virtualpokedex.ui.list;

import com.pokemon.virtualpokedex.data.repository.PokemonRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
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
public final class ListViewModel_Factory implements Factory<ListViewModel> {
  private final Provider<PokemonRepository> repositoryProvider;

  private ListViewModel_Factory(Provider<PokemonRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ListViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static ListViewModel_Factory create(Provider<PokemonRepository> repositoryProvider) {
    return new ListViewModel_Factory(repositoryProvider);
  }

  public static ListViewModel newInstance(PokemonRepository repository) {
    return new ListViewModel(repository);
  }
}
