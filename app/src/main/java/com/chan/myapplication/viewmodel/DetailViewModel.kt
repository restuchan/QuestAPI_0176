@file:OptIn(InternalSerializationApi::class)
package com.chan.myapplication.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.chan.myapplication.modeldata.DataSiswa
import kotlinx.serialization.InternalSerializationApi
import com.chan.myapplication.repositori.RepositoryDataSiswa
import com.chan.myapplication.uicontroller.route.DestinasiDetail

sealed interface StatusUIDetail {
    data class Success(val satuSiswa: DataSiswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail

}


class DetailViewModel(savedStateHandle: SavedStateHandle,private val repositoryDataSiswa: RepositoryDataSiswa):
    ViewModel() {

    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])
}