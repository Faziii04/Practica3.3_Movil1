package com.example.practica31

import android.os.Parcel
import android.os.Parcelable

data class Cliente(
    val nombre: String,
    val usuario: String,
    val password: String,
    val fotoUri: String
) : Parcelable {
    constructor(parcel: Parcel) : this(
        nombre = parcel.readString().orEmpty(),
        usuario = parcel.readString().orEmpty(),
        password = parcel.readString().orEmpty(),
        fotoUri = parcel.readString().orEmpty()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(nombre)
        parcel.writeString(usuario)
        parcel.writeString(password)
        parcel.writeString(fotoUri)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<Cliente> {
        override fun createFromParcel(parcel: Parcel): Cliente = Cliente(parcel)

        override fun newArray(size: Int): Array<Cliente?> = arrayOfNulls(size)
    }
}

