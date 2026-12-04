package com.chan.myapplication.uicontroller.route

import com.chan.myapplication.R

object DestinasiDetail: DestinasiNavigasi {
    override val route = "detail_siswa"

    override val titleRes = R.string.detail_siswa

    const val itemIdArg = "idSiswa"

    val routeWithArgs = "$route/{$itemIdArg}"
}