package com.chan.myapplication.modeldata

import com.chan.myapplication.viewmodel.DetailSiswa
import com.chan.myapplication.viewmodel.UIStateSiswa
import com.chan.myapplication.viewmodel.toDetailSiswa
import kotlinx.serialization.Serializable

@Serializable
data class DataSiswa(
    val id: Int,
    val nama: String,
    val alamat: String,
    val telpon: String
)

data class UISTateSiswa(
    val detailSiswa: DetailSiswa = DetailSiswa(),
    val isEntryValid: Boolean = false
)

data class DetailSiswa(
    val id: Int = 0,
    val nama: String = "",
    val alamat: String = "",
    val telpon: String = "",
)
