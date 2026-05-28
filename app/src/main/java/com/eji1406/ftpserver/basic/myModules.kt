package com.eji1406.ftpserver.basic

import androidx.room.Room
import com.eji1406.ftpserver.MainViewModel
import com.eji1406.ftpserver.data.FtpDatabase
import com.eji1406.ftpserver.data.config.FtpServerConfigRepositoryImpl
import com.eji1406.ftpserver.data.config.RealFtpServerConfigRepository
import com.eji1406.ftpserver.data.repository.FtpLogRepository
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val myModules = module {
    single<FtpDatabase> { Room.databaseBuilder(androidContext(), FtpDatabase::class.java, "ftp_database").build() }
    single { FtpLogRepository(get()) }
    single<FtpServerConfigRepositoryImpl> { RealFtpServerConfigRepository(androidContext()) }
    viewModel { MainViewModel(get(), get(), get()) }
}