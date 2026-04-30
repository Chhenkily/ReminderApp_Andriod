package kh.com.chhenkily.developer.course.reminder_app.presentation.privacy

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyPolicyScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Privacy Policy", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Privacy Policy for Reminder App",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            PrivacySection(
                title = "1. Information We Collect",
                content = "We collect information you provide directly to us when you create reminders, such as titles, descriptions, dates, and times. We do not sell or share this personal information with third parties."
            )

            PrivacySection(
                title = "2. How We Use Information",
                content = "We use the information we collect to provide, maintain, and improve our services, including to schedule your reminders and send you notifications."
            )

            PrivacySection(
                title = "3. Data Storage",
                content = "Your reminder data is stored locally on your device using a Room database. We do not store your data on our servers unless you explicitly opt-in for cloud synchronization features (if available)."
            )

            PrivacySection(
                title = "4. Security",
                content = "We take reasonable measures to protect your information from loss, theft, misuse, and unauthorized access. However, no method of transmission over the internet or method of electronic storage is 100% secure."
            )

            PrivacySection(
                title = "5. Changes to This Policy",
                content = "We may update our Privacy Policy from time to time. We will notify you of any changes by posting the new Privacy Policy on this page."
            )

            PrivacySection(
                title = "6. Contact Us",
                content = "If you have any questions about this Privacy Policy, please contact us at support@reminderapp.com."
            )

            Spacer(modifier = Modifier.height(32.dp))
            Text(
                text = "Last updated: October 2023",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.outline
            )
        }
    }
}

@Composable
fun PrivacySection(title: String, content: String) {
    Column(modifier = Modifier.padding(bottom = 16.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = content,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
