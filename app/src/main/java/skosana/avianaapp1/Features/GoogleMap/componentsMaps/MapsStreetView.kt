package skosana.avianaapp1.Features.GoogleMap.componentsMaps

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.google.android.gms.maps.StreetViewPanoramaOptions
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.streetview.StreetView

import skosana.avianaapp1.Features.GoogleMap.Utils.LocationUtils
import skosana.avianaapp1.Presentation.Navigation.MapsViewModel


@Composable
fun MapStreetView(
    currentLocation: LatLng,
    mapsViewModel: MapsViewModel
) {
    val location = remember {
        LocationUtils.getPosition(currentLocation)
    }
    //val edmontonCanadaPlace = LatLng(53.543140171924016, -113.48595856458006)
    StreetView(
        streetViewPanoramaOptionsFactory = {
            StreetViewPanoramaOptions().position(location)
        }
    )
}