package skosana.avianaapp1.Domain.Models.NotableBirdSightings


import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName
import io.realm.kotlin.Realm
import io.realm.kotlin.types.RealmObject
import kotlinx.coroutines.flow.Flow
import org.mongodb.kbson.ObjectId

data class NotableBirdSightings(
    @SerializedName("comName")
    val comName: String = "",
    @SerializedName("howMany")
    val howMany: Int = 0,
    @SerializedName("lat")
    val lat: Double = 0.0,
    @SerializedName("lng")
    val lng: Double = 0.0,
    @SerializedName("locId")
    val locId: String = "",
    @SerializedName("locName")
    val locName: String = "",
    @SerializedName("locationPrivate")
    val locationPrivate: Boolean = false,
    @SerializedName("obsDt")
    val obsDt: String = "",
    @SerializedName("obsReviewed")
    val obsReviewed: Boolean = false,
    @SerializedName("obsValid")
    val obsValid: Boolean = false,
    @SerializedName("sciName")
    val sciName: String = "",
    @SerializedName("speciesCode")
    val speciesCode: String = "",
    @SerializedName("subId")
    val subId: String = ""
) {
    fun NotableBirdSightings.toMapDisplay() {



    }
}

open class NotableBirdSightingsLocal : RealmObject {
    @PrimaryKey
    var _id: ObjectId = ObjectId()

    @SerializedName("comName")
    var comName: String = ""

    @SerializedName("howMany")
    var howMany: Int = 0

    @SerializedName("lat")
    var lat: Double = 0.0

    @SerializedName("lng")
    var lng: Double = 0.0

    @SerializedName("locId")
    var locId: String = ""

    @SerializedName("locName")
    var locName: String = ""

    @SerializedName("locationPrivate")
    var locationPrivate: Boolean = false

    @SerializedName("obsDt")
    var obsDt: String = ""

    @SerializedName("obsReviewed")
    var obsReviewed: Boolean = false

    @SerializedName("obsValid")
    var obsValid: Boolean = false

    @SerializedName("sciName")
    var sciName: String = ""

    @SerializedName("speciesCode")
    var speciesCode: String = ""

    @SerializedName("subId")
    var subId: String = ""

    var createdAt: Long = System.currentTimeMillis()
    var isFavorite: Boolean = false

    constructor()

    constructor(
        comName: String,
        howMany: Int,
        lat: Double,
        lng: Double,
        locId: String,
        locName: String,
        locationPrivate: Boolean,
        obsDt: String,
        obsReviewed: Boolean,
        obsValid: Boolean,
        sciName: String,
        speciesCode: String,
        subId: String
    ) {
        this.comName = comName
        this.howMany = howMany
        this.lat = lat
        this.lng = lng
        this.locId = locId
        this.locName = locName
        this.locationPrivate = locationPrivate
        this.obsDt = obsDt
        this.obsReviewed = obsReviewed
        this.obsValid = obsValid
        this.sciName = sciName
        this.speciesCode = speciesCode
        this.subId = subId
    }

    fun toMapDisplay(): Map<String, Any> {
        return mapOf(
            "commonName" to comName,
            "scientificName" to sciName,
            "count" to howMany,
            "location" to locName,
            "date" to obsDt,
            "coordinates" to "($lat, $lng)",
            "speciesCode" to speciesCode,
            "isFavorite" to isFavorite
        )
    }

    fun getFormattedDate(): String {
        return try {
            // Simple date formatting - you can enhance this
            obsDt.replace("T", " ").substringBeforeLast("-")
        } catch (e: Exception) {
            obsDt
        }
    }

    fun getLocationCoordinates(): String {
        return String.format("%.4f, %.4f", lat, lng)
    }
}


