package com.example.myapplication.db.fb

import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.DocumentChange

class FBDatabase {

    interface Listener {
        fun onUserLoaded(user: FBUser)
        fun onUserSignOut()
        fun onCityAdded(city: FBCity)
        fun onCityUpdated(city: FBCity)
        fun onCityRemoved(city: FBCity)
    }

    private val auth = Firebase.auth
    private val db = Firebase.firestore

    private var citiesListReg: ListenerRegistration? = null
    private var listener: Listener? = null

    init {
        auth.addAuthStateListener { firebaseAuth ->

            val currentUser = firebaseAuth.currentUser

            if (currentUser == null) {
                citiesListReg?.remove()
                citiesListReg = null
                listener?.onUserSignOut()
                return@addAuthStateListener
            }

            val uid = currentUser.uid

            db.collection("users")
                .document(uid)
                .get()
                .addOnSuccessListener { document ->
                    val user = document.toObject(FBUser::class.java)

                    if (user != null) {
                        listener?.onUserLoaded(user)
                    }
                }

            citiesListReg?.remove()

            citiesListReg = db.collection("users")
                .document(uid)
                .collection("cities")
                .addSnapshotListener { snapshot, error ->

                    if (error != null || snapshot == null) {
                        return@addSnapshotListener
                    }

                    for (change in snapshot.documentChanges) {
                        val city = change.document.toObject(FBCity::class.java)

                        when (change.type) {
                            DocumentChange.Type.ADDED ->
                                listener?.onCityAdded(city)

                            DocumentChange.Type.MODIFIED ->
                                listener?.onCityUpdated(city)

                            DocumentChange.Type.REMOVED ->
                                listener?.onCityRemoved(city)
                        }
                    }
                }
        }
    }

    fun setListener(listener: Listener) {
        this.listener = listener
    }

    fun register(user: FBUser) {
        val currentUser = auth.currentUser ?: return
        val uid = currentUser.uid

        db.collection("users")
            .document(uid)
            .set(user)
    }

    fun add(city: FBCity) {
        val currentUser = auth.currentUser ?: return
        val cityName = city.name ?: return
        val uid = currentUser.uid

        db.collection("users")
            .document(uid)
            .collection("cities")
            .document(cityName)
            .set(city)
    }

    fun remove(city: FBCity) {
        val currentUser = auth.currentUser ?: return
        val cityName = city.name ?: return
        val uid = currentUser.uid

        db.collection("users")
            .document(uid)
            .collection("cities")
            .document(cityName)
            .delete()
    }
}
