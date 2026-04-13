package com.pwhs.quickmem.presentation.app.study_set.studies.flip.component

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun SM2ActionButtons(
    onQualitySelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        // Lại (Quên) - Điểm 0 (Màu đỏ)
        Button(
            onClick = { onQualitySelected(0) },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE53935))
        ) { Text("Lại", fontWeight = FontWeight.Bold) }

        // Khó - Điểm 3 (Màu cam)
        Button(
            onClick = { onQualitySelected(3) },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFB8C00))
        ) { Text("Khó", fontWeight = FontWeight.Bold) }

        // Tốt - Điểm 4 (Màu xanh lá)
        Button(
            onClick = { onQualitySelected(4) },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF43A047))
        ) { Text("Tốt", fontWeight = FontWeight.Bold) }

        // Dễ - Điểm 5 (Màu xanh dương)
        Button(
            onClick = { onQualitySelected(5) },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5))
        ) { Text("Dễ", fontWeight = FontWeight.Bold) }
    }
}