package skosana.avianaapp1.Domain.Services

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import skosana.avianaapp1.Domain.Models.NotableBirdSightings.NotableBirdSightings
import java.util.UUID

class FirebaseBirdService {
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    private val collection = db.collection("bird_sightings")

    suspend fun saveBirdSighting(birdSighting: NotableBirdSightings): Result<String> {
        return try {
            // Generate a unique ID for the sighting
            val sightingId = UUID.randomUUID().toString()
            val sightingWithId = birdSighting.copy( sightingId)


            // Save to Firebase
            collection.document(sightingId)
                .set(sightingWithId)
                .await()

            Result.Success(sightingId)
        } catch (e: Exception) {
           // Result.success(birdSighting)
            Result.Error(e.message )
        }
    }

    suspend fun getUserBirdSightings(userId: String? = auth.currentUser?.uid): Result<List<NotableBirdSightings>> {
        return try {
            val snapshot = collection
                .whereEqualTo("userId", userId)
                .orderBy("timestamp", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .get()
                .await()

            val sightings = snapshot.toObjects(NotableBirdSightings::class.java)
            Result.Success(sightings)
        } catch (e: Exception) {
            Result.Error(e?.message)
        }
    }
}

// Result sealed class
sealed class Result<out T> {
    data class Success<out T>(val data: T) : Result<T>()
    data class Error(val message: String?) : Result<Nothing>()
}