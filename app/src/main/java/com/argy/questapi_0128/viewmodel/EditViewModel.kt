package com.argy.questapi_0128.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.argy.questapi_0128.repositori.RepositoryDataSiswa
import com.argy.questapi_0128.uicontroller.route.DestinasiDetail
import com.argy.questapi_0128.uicontroller.viewmodel.DetailsSiswa
import com.argy.questapi_0128.uicontroller.viewmodel.UIStateSiswa
import com.argy.questapi_0128.uicontroller.viewmodel.toUiStateSiswa
import kotlinx.coroutines.launch
import retrofit2.Response
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.argy.questapi_0128.uicontroller.viewmodel.toDataSiswa


class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    init {
        viewModelScope.launch {
            uiStateSiswa = repositoryDataSiswa.getSatuSiswa(idSiswa)
                .toUiStateSiswa(true)
        }
    }

    fun updateUiState(detailSiswa: DetailsSiswa) {
        uiStateSiswa =
            UIStateSiswa(detailsSiswa = detailSiswa, isEntryValid = validasiInput(detailSiswa))
    }

    private fun validasiInput(uiState: DetailsSiswa = uiStateSiswa.detailsSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    suspend fun editSatuSiswa() {
        if (validasiInput(uiStateSiswa.detailsSiswa)) {
            val call: Response<Void> = repositoryDataSiswa.editSatuSiswa(idSiswa, uiStateSiswa.detailsSiswa.toDataSiswa())

            if (call.isSuccessful) {
                println("Update Sukses : ${call.message()}")
            } else {
                println("Update Error : ${call.errorBody()}")
            }
        }
    }
}