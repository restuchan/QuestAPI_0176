@file:OptIn(InternalSerializationApi::class)
package com.chan.myapplication.viewmodel

import com.chan.myapplication.modeldata.DataSiswa
import kotlinx.serialization.InternalSerializationApi

sealed interface StatusUIDetail {
    data class Success(val satuSiswa: DataSiswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail

}