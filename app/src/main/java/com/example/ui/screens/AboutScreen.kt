package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.GoldVortex
import com.example.ui.theme.TardisBlue

@Composable
fun AboutScreen(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
            .padding(16.dp)
            .padding(bottom = 90.dp)
    ) {
        // App Logo Icon and Title
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .background(TardisBlue, RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("D+", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Doctor+ Classic",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Text(
                    text = "O Clássico Renovado • Versão 1.5.0",
                    fontSize = 12.sp,
                    color = GoldVortex,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        // Section 1: Intro Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Uma Nova Forma de Viajar no Tempo",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Text(
                    text = "Antes de tudo, agradecemos ao Cunningmunki, idealizador de assistir à série clássica de Doctor Who em formato de episódios convencionais fluídos. Este projeto reorganiza os arcos clássicos para o público brasileiro, com a adição de legendas em português criadas com dedicação pela equipe do Universo Who, para que fãs possam apreciar a era clássica sem barreiras linguísticas.",
                    fontSize = 13.sp,
                    color = Color.LightGray,
                    lineHeight = 20.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Section 2: Core Philosophy / Features
        Text(
            text = "A Revolução Doctor+",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = "• Reorganização de Arcos: Os arcos narrativos clássicos longos são compilados em episódios convencionais dinâmicos para maratonas fluídas.\n\n" +
                   "• Efeitos Especiais Modernizados: Diversas histórias receberam novos efeitos especiais e sonoros para enriquecer momentos icônicos como as viagens na TARDIS e batalhas.\n\n" +
                   "• Legendas Em Português: Conteúdo 100% traduzido para proporcionar imersão completa.\n\n" +
                   "• Simplicidade Absoluta: Sem login, sem anúncios, sem rastreadores. Apenas dê play e assista.",
            fontSize = 13.sp,
            color = Color.LightGray,
            lineHeight = 20.sp,
            modifier = Modifier.padding(horizontal = 4.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Section 3: Collaborators List
        Text(
            text = "👥 Colaboradores",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        CollaboratorRow(name = "Eduardo Uruguaiano Frasão", role = "Idealização do projeto")
        CollaboratorRow(name = "Loganwk", role = "Conceito da versão em episódios")
        CollaboratorRow(name = "MahBlue Series", role = "Legendagem e organização")
        CollaboratorRow(name = "JC", role = "Legendagem e organização")
        CollaboratorRow(name = "Universo Who", role = "Legendagem em português")

        Spacer(modifier = Modifier.height(20.dp))

        // Section 4: How to Contribute
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = TardisBlue.copy(alpha = 0.15f)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "🤝 Como Contribuir?",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Text(
                    text = "O Doctor+ é um projeto feito por fãs e para fãs, sem qualquer finalidade comercial. Se você quer ajudar com legendas em português, organização de episódios, ou quer compartilhar sua paixão por Doctor Who, junte-se ao Universo Who!",
                    fontSize = 13.sp,
                    color = Color.LightGray,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://drive.google.com/drive/folders/1PtsYIZSOuXIkcS2BQotdUD8Tl_8YznsT"))
                        context.startActivity(intent)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = TardisBlue),
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Saber Mais", fontSize = 12.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Section 5: Legal Disclaimer
        Text(
            text = "© 2021–2026 Projeto Doctor+. Todos os direitos reservados. Doctor Who pertence à BBC e seus respectivos detentores de direitos. O Doctor+ é uma iniciativa sem fins lucrativos criada puramente para enriquecer a comunidade de ficção científica do Brasil.",
            fontSize = 10.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun CollaboratorRow(name: String, role: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = name,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            text = role,
            fontSize = 12.sp,
            color = GoldVortex,
            fontStyle = FontStyle.Italic
        )
    }
    HorizontalDivider(color = Color.Gray.copy(alpha = 0.2f))
}
