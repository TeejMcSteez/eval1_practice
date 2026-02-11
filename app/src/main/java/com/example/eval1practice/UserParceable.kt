package com.example.eval1practice

import android.os.Parcel
import android.os.Parcelable

data class UserParceable(val name: String, val email: String, val id: String): Parcelable {
    constructor(parcel: Parcel): this (
        name = parcel.readString() ?: "",
        email = parcel.readString() ?: "",
        id = parcel.readString() ?: ""
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(name)
        parcel.writeString(email)
        parcel.writeString(id)
    }

    override fun describeContents() = 0

    companion object CREATOR: Parcelable.Creator<UserParceable> {
        override fun createFromParcel(source: Parcel) = UserParceable(source)
        override fun newArray(size: Int): Array<out UserParceable?> = arrayOfNulls(size)
    }

}