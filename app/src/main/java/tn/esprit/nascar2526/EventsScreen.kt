package tn.esprit.nascar2526

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tn.esprit.nascar2526.R
import tn.esprit.nascar2526.ui.theme.Nascar2526Theme


@Composable
fun EventsScreen(modifier: Modifier = Modifier) {


    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp),
        modifier = modifier
            .padding(vertical = 10.dp)
            .fillMaxSize(),

        ) {
        EventItem(
            R.drawable.ic_event1,
            stringResource(R.string.event1),
            stringResource(R.string.eventDate1),
        )
        EventItem(
            R.drawable.ic_event2,
            stringResource(R.string.event2),
            stringResource(R.string.eventDate2),
        )
        EventItem(
            R.drawable.ic_event3,
            stringResource(R.string.event3),
            stringResource(R.string.eventDate3),
        )
        EventItem(
            R.drawable.ic_event4,
            stringResource(R.string.event4),
            stringResource(R.string.eventDate4),
        )
    }

}


@Composable
fun EventItem(image: Int, title: String, date: String) {
    Card(
        onClick = {},
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 10.dp),
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .height(150.dp)
    ) {
        Row {
            Image(
                painter = painterResource(id = image),
                contentDescription = "",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .padding(10.dp)
                    .fillMaxHeight()
            )
            Column(
                modifier = Modifier
                    .padding(vertical = 20.dp)
                    .fillMaxHeight(), verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Text(
                    text = title,
                    textAlign = TextAlign.Center,
                    style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 20.sp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                )
                Text(
                    text = date,
                    textAlign = TextAlign.Center,
                    color = Color.Red,
                    style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 14.sp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                )
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun EventsScreenPreview() {
    Nascar2526Theme {
        EventsScreen()
    }
}