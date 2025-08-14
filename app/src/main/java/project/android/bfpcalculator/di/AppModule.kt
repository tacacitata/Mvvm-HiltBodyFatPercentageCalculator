package project.android.bfpcalculator.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import project.android.bfpcalculator.data.repository.BfpRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideBfpRepository(): BfpRepository {
        return BfpRepository()
    }
}