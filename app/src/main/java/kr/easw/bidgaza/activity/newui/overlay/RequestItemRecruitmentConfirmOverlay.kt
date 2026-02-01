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
                    .width(320.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.White)
                    .padding(28.dp),

                ) {
                Text(
                    text = "매물 접수 신청",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1A1A)
                )
                
                VerticalSpacer(16.dp)
                
                Text(buildAnnotatedString {
                    withStyle(SpanStyle(fontWeight = FontWeight.SemiBold, color = Color(0xFF424CFF))) {
                        append(data.summary.caseNumber)
                    }
                    append(" 매물에 접수 신청을 하시겠습니까?")
                }, fontSize = 16.sp, lineHeight = 24.sp, color = Color(0xFF4A4A4A))

                VerticalSpacer(28.dp)

                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TextButton(
                        onClick = { closeAction() },
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFFF5F5F5))
                    ) {
                        Text(
                            "취소",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Color(0xFF666666)
                        )
                    }

                    TextButton(
                        onClick = {
                            val intent = Intent(context, UserMainPanelActivity::class.java)
                            intent.putExtra("itemId", itemId)
                            context.startActivity(intent)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFF424CFF))
                    ) {
                        Text(
                            "확인",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}