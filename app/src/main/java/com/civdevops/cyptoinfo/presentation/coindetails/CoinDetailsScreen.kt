package com.civdevops.cyptoinfo.presentation.coindetails

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.civdevops.cyptoinfo.common.formatDate
import com.civdevops.cyptoinfo.presentation.coindetails.components.CoinDetailsHeader
import com.civdevops.cyptoinfo.presentation.coindetails.components.CoinDetailsInfoSection
import com.civdevops.cyptoinfo.presentation.coindetails.components.CoinDetailsSection
import com.civdevops.cyptoinfo.presentation.coindetails.components.CoinDetailsWhitePaper

@Composable
fun CoinDetailsScreen(
    coinDetailsViewModel: CoinDetailsViewModel = hiltViewModel()
) {
    val state = coinDetailsViewModel.state
    val uriHandler = LocalUriHandler.current

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        state.value.data?.let {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                CoinDetailsHeader(
                    name = it.name,
                    title = it.title,
                    status = it.isActive,
                    logo = it.logo
                )

                LazyColumn(
                    Modifier.fillMaxHeight()
                ) {
                    item {
                        it.description?.let { description ->
                            CoinDetailsSection(
                                title = "Description",
                                detail = description
                            )
                        }

                        it.startedAt?.let { date ->
                            CoinDetailsSection(
                                title = "Started On",
                                detail = formatDate(date, "dd MMM yyyy, hh:mm a")
                            )
                        }

                        CoinDetailsInfoSection(
                            header = "Information",
                            infoList = it.infoList
                        )

                        it.tags?.let { tags ->
                            CoinDetailsInfoSection(
                                header = "Tags",
                                infoList = tags
                            )
                        }

                        it.whitepaper.link?.let { uri ->
                            CoinDetailsWhitePaper() {
                                 uriHandler.openUri(uri)
                            }
                        }
                    }
                }
            }
        }

        if (state.value.isLoading) {
            CircularProgressIndicator(
                modifier = Modifier
                    .width(32.dp)
                    .height(32.dp)
            )
        }

        state.value.error?.let {
            Text(
                text = it,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Red,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}