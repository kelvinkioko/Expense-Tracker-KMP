package com.kmp.expensetracker.designsystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import kmpexpensetracker.shared.generated.resources.Res
import kmpexpensetracker.shared.generated.resources.montserrat_bold
import kmpexpensetracker.shared.generated.resources.montserrat_extrabold
import kmpexpensetracker.shared.generated.resources.montserrat_light
import kmpexpensetracker.shared.generated.resources.montserrat_medium
import kmpexpensetracker.shared.generated.resources.montserrat_regular
import kmpexpensetracker.shared.generated.resources.montserrat_semibold
import org.jetbrains.compose.resources.Font

object AppFonts {
    @Composable
    fun montserrat(): FontFamily = FontFamily(
        Font(Res.font.montserrat_light, weight = FontWeight.Light),
        Font(Res.font.montserrat_regular, weight = FontWeight.Normal),
        Font(Res.font.montserrat_medium, weight = FontWeight.Medium),
        Font(Res.font.montserrat_semibold, weight = FontWeight.SemiBold),
        Font(Res.font.montserrat_bold, weight = FontWeight.Bold),
        Font(Res.font.montserrat_extrabold, weight = FontWeight.ExtraBold),
    )
}