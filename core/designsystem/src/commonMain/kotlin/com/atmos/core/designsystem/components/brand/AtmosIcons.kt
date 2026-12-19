package com.atmos.core.designsystem.components.brand

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp

object AtmosIcons {

    val Sun: ImageVector by lazy {
        icon(
            "Sun",
            "M8,12a4,4 0 1,0 8,0a4,4 0 1,0 -8,0",
            "M12,2v2", "M12,20v2", "M2,12h2", "M20,12h2",
            "M4.9,4.9l1.4,1.4", "M17.7,17.7l1.4,1.4",
            "M4.9,19.1l1.4,-1.4", "M17.7,6.3l1.4,-1.4"
        )
    }

    val Moon: ImageVector by lazy {
        icon("Moon", "M20,14.5A8.5,8.5 0 1,1 9.5,4A7,7 0 0,0 20,14.5z")
    }

    val Location: ImageVector by lazy {
        icon(
            "Location",
            "M5,12a7,7 0 1,0 14,0a7,7 0 1,0 -14,0",
            "M9,12a3,3 0 1,0 6,0a3,3 0 1,0 -6,0",
            "M12,2v3", "M12,19v3", "M2,12h3", "M19,12h3"
        )
    }

    val PartlyCloudy: ImageVector by lazy {
        icon(
            "PartlyCloudy",
            "M7,21a4,4 0 1,1 0.9,-7.9a5,5 0 0,1 9.1,2.4a2.8,2.8 0 0,1 -0.5,5.5z",
            "M9.2,8.5a5,5 0 0,1 9.3,3",
            "M13.5,1v1.5", "M6.3,4.2l1.1,1.1", "M21,4.2l-1.1,1.1", "M21.5,10h1.5"
        )
    }

    val Search: ImageVector by lazy {
        icon("Search", "M4,10a6,6 0 1,0 12,0a6,6 0 1,0 -12,0", "M14.5,14.5l6,6")
    }

    val Check: ImageVector by lazy { icon("Check", "M5,12.5l4.5,4.5l9.5,-10") }

    val CheckCircle: ImageVector by lazy {
        icon("CheckCircle", CIRCLE, "M8,12.3l2.8,2.8l5.2,-5.6")
    }

    val AddCircle: ImageVector by lazy { icon("AddCircle", CIRCLE, "M12,8v8", "M8,12h8") }

    val ArrowLeft: ImageVector by lazy { icon("ArrowLeft", "M20,12h-16", "M11,5l-7,7l7,7") }

    val ArrowRight: ImageVector by lazy { icon("ArrowRight", "M4,12h16", "M13,5l7,7l-7,7") }

    val GlobeSearch: ImageVector by lazy {
        icon(
            "GlobeSearch",
            "M20.5,9.5a9,9 0 1,0 -9.2,11.5",
            "M3.6,9h7", "M3.6,15h5.5",
            "M12,3c-3,3 -4,8 -2,14", "M12,3c1.6,1.6 2.6,3.6 3,6",
            "M13,15.5a3.5,3.5 0 1,0 7,0a3.5,3.5 0 1,0 -7,0", "M19.2,18.2l2.8,2.8"
        )
    }

    val Verified: ImageVector by lazy {
        icon(
            "Verified",
            "M12,2.5l2.6,1.9l3.2,0l1,3.1l2.6,1.9l-1,3.1l1,3.1l-2.6,1.9l-1,3.1l-3.2,0l-2.6,1.9" +
                    "l-2.6,-1.9l-3.2,0l-1,-3.1l-2.6,-1.9l1,-3.1l-1,-3.1l2.6,-1.9l1,-3.1l3.2,0z",
            "M8.5,12.3l2.5,2.5l4.6,-5"
        )
    }

    private const val CIRCLE = "M3,12a9,9 0 1,0 18,0a9,9 0 1,0 -18,0"

    private fun icon(name: String, vararg paths: String): ImageVector =
        ImageVector.Builder(
            name = name,
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            paths.forEach { path ->
                addPath(
                    pathData = addPathNodes(path),
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 1.8f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                )
            }
        }.build()
}