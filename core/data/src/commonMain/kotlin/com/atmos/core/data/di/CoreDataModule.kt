package com.atmos.core.data.di


import com.atmos.core.data.logging.KermitLogger
import com.atmos.core.data.networking.HttpClientFactory
import com.atmos.core.domain.logging.AtmosLogger
import org.koin.core.module.Module
import org.koin.dsl.module


expect val platformCoreDataModule: Module


val coreDataModule = module {
    includes(platformCoreDataModule)
    single<AtmosLogger> { KermitLogger }
    single {
        HttpClientFactory(
            atmosLogger = get()
        ).create(get())
    }

}