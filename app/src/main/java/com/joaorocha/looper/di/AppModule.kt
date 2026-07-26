package com.joaorocha.looper.di

import android.content.Context
import androidx.room.Room
import com.joaorocha.looper.data.local.AppDatabase
import com.joaorocha.looper.data.local.StudyTopicDao
import com.joaorocha.looper.data.repository.StudyRepositoryImpl
import com.joaorocha.looper.domain.repository.StudyRepository
import com.joaorocha.looper.domain.strategy.AlgorithmStrategy
import com.joaorocha.looper.domain.strategy.FixedIntervalStrategy
import com.joaorocha.looper.domain.strategy.ProgressiveIntervalStrategy
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "study_time_db"
        ).build()
    }

    @Provides
    fun provideStudyTopicDao(database: AppDatabase): StudyTopicDao {
        return database.studyTopicDao()
    }

    @Provides
    @Singleton
    fun provideStudyRepository(dao: StudyTopicDao): StudyRepository {
        return StudyRepositoryImpl(dao)
    }

    @Provides
    @Singleton
    fun provideAlgorithmStrategy(): AlgorithmStrategy {
        return FixedIntervalStrategy()
        //return ProgressiveIntervalStrategy()
    }
}
