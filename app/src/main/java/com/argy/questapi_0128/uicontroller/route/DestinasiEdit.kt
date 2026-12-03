package com.argy.questapi_0128.uicontroller.route
import com.argy.questapi_0128.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "item_edit"

    override val titleRes = R.string.edit_siswa
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}