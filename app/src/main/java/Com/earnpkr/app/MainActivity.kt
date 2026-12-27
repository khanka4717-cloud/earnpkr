package Com.earnpkr.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { EarnPkrApp() }
    }
}

@Composable
fun EarnPkrApp() {
    var balance by remember { mutableIntStateOf(0) }
    var notice by remember { mutableStateOf("Yeh demo balance hai. Abhi real cash ya ads connected nahi hain.") }
    MaterialTheme(colorScheme = lightColorScheme(primary = androidx.compose.ui.graphics.Color(0xFF087F5B))) {
        Scaffold { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text("Earn PKR", fontSize = 30.sp, fontWeight = FontWeight.Bold)
                    Text("Assalam-o-Alaikum 👋", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                    ) {
                        Column(Modifier.padding(20.dp)) {
                            Text("Available demo balance")
                            Text("Rs. $balance", fontSize = 34.sp, fontWeight = FontWeight.Bold)
                            Text("Minimum withdrawal: Rs. 500")
                        }
                    }
                }
                item { Text("Earn rewards", fontSize = 20.sp, fontWeight = FontWeight.Bold) }
                item { DemoTask("Daily check-in", "Sample task only", 10) { balance += 10 } }
                item { DemoTask("Learning tip", "Sample task only", 5) { balance += 5 } }
                item { DemoTask("Sample quiz", "Sample task only", 15) { balance += 15 } }
                item {
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Wallet & withdrawal", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Text("Withdrawal request Rs. 500 balance hone par hi eligible hogi.")
                            Button(
                                onClick = { notice = if (balance >= 500) "Demo withdrawal flow abhi setup hona baqi hai." else "Withdrawal ke liye kam az kam Rs. 500 chahiye." },
                                modifier = Modifier.fillMaxWidth()
                            ) { Text("Request withdrawal") }
                            Text(notice, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
                item {
                    Text(
                        "Prototype only. Demo credits ki cash value nahi. Launch se pehle secure accounts, approved reward provider, server-side wallet, fraud checks aur verified payments zaroori hain.",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun DemoTask(title: String, subtitle: String, reward: Int, onEarn: () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.SemiBold)
                Text(subtitle, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("+ Rs. $reward demo", color = MaterialTheme.colorScheme.primary)
            }
            Button(onClick = onEarn) { Text("Try") }
        }
    }
}
