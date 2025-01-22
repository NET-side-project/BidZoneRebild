package kr.easw.bidgaza.activity.newui.overlay

import android.content.Context
import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kr.easw.bidgaza.activity.user.UserMainPanelActivity
import kr.easw.bidgaza.data.requests.EstateDetail
import kr.easw.bidgaza.util.AlignedColumn
import kr.easw.bidgaza.util.VerticalSpacer


@Composable
fun RequestItemRecruitmentConfirmOverlay(
    context: Context, visible: Boolean, itemId: Long, data: EstateDetail, redirector: (String) -> Unit, closeAction: () -> Unit
) {
    AnimatedVisibility(
        visible = visible,
        Modifier
            .fillMaxSize()
            .background(Color.LightGray.copy(0.6f))
            .clickable(
                remember {
                    MutableInteractionSource()
                }, null
            ) {},
        enter = fadeIn(), exit = fadeOut(),
    ) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            AlignedColumn(
                Modifier
                    .width(300.dp)
                    .height(160.dp)
                    .clip(RoundedCornerShape(15.dp))
                    .background(Color.White)
                    .padding(20.dp),

                ) {
                Text(buildAnnotatedString {
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                        append(data.summary.caseNumber)
                    }
                    append(" 매물에 접수 신청을 하시겠습니까?")
                }, fontSize = 19.sp, lineHeight = 19.sp)

                VerticalSpacer(20.dp)

                Row(
                    Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    TextButton(
                        onClick = {
                            val intent = Intent(context, UserMainPanelActivity::class.java)
                            intent.putExtra("itemId", itemId)
                            context.startActivity(intent)
                        },
                        modifier = Modifier
                            .clip(
                                RoundedCornerShape(15.dp)
                            )
                            .background(Color(66, 76, 255))
                            .border(1.dp, Color.LightGray, RoundedCornerShape(15.dp))
                            .padding(10.dp)
                    ) {
                        Text("예", color = Color.White, fontWeight = FontWeight.ExtraBold)
                    }

                    TextButton(
                        onClick = { closeAction() }, modifier = Modifier
                            .clip(
                                RoundedCornerShape(15.dp)
                            )
                            .background(Color.White)
                            .border(1.dp, Color.LightGray, RoundedCornerShape(15.dp))
                            .padding(10.dp)
                    ) {
                        Text("아니오", fontWeight = FontWeight.ExtraBold)
                    }
                }
            }
        }
    }
}