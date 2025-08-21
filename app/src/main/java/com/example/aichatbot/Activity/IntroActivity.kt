package com.example.aichatbot.Activity

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.core.view.WindowCompat
import com.example.aichatbot.MainActivity
import com.example.aichatbot.R

class IntroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContent{
            IntoScreenPreview (onGetStartedClick={
                startActivity(Intent(this,MainActivity::class.java))
            })
        }
    }
}

@Composable
fun IntoScreenPreview(onGetStartedClick: () -> Unit){
    IntroScreen (onGetStartedClick=onGetStartedClick)
}

@Composable
fun IntroScreen(onGetStartedClick: ()->Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(WindowInsets.systemBars.asPaddingValues())
            .background(Color.White)
    ){
        ConstraintLayout(
            modifier=Modifier.background(Color.White)
        ) {
            val(backgroundImage,logoImg,titleTxt,subtitleTxt,buttonBox)=createRefs()
            Image(painter = painterResource(id = R.drawable.background_intro),
                contentDescription =null,
                modifier= Modifier
                    .constrainAs(backgroundImage) {
                        top.linkTo(parent.top)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }
                    .fillMaxWidth()
                    .height(600.dp),// Remove fixed size
                contentScale = ContentScale.FillBounds
            )
            Text(
                text="AI CHATBOT",
                fontSize=50.sp,
                fontWeight= FontWeight.Bold,
                color=Color.Black,
                modifier= Modifier
                    .padding(top = 102.dp)
                    .constrainAs(titleTxt) {
                        top.linkTo(parent.top)
                        bottom.linkTo(logoImg.top, margin = 16.dp)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        verticalBias = 0.0f
                    }
            )
            Image(painter = painterResource(id = R.drawable.logo), contentDescription =null,
                modifier=Modifier.run{
                    constrainAs(logoImg) {
                        top.linkTo(backgroundImage.top)
                        bottom.linkTo(backgroundImage.bottom)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }
                        .width(300.dp)
                        .height(300.dp)
                }
                , contentScale = ContentScale.Fit
            )
            Text(
                text="AI CHATBOT APP",
                fontSize=30.sp,
                fontWeight=FontWeight.Bold,
                color=Color.Blue,
                modifier= Modifier
                    .padding(top = 102.dp)
                    .constrainAs(subtitleTxt) {
                        top.linkTo(logoImg.bottom, margin = 16.dp)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }
            )
            GetStartedButton(
                onClick=onGetStartedClick,
                modifier= Modifier
                    .padding(top = 48.dp)
                    .constrainAs(buttonBox) {
                        top.linkTo(backgroundImage.bottom)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }
            )

        }
    }
}
@Composable
fun GetStartedButton(onClick: ()->Unit,modifier: Modifier=Modifier) {
    Button(onClick=onClick,
        colors=ButtonDefaults.buttonColors(
            contentColor = colorResource(R.color.teal_200)
        ),
        shape = RoundedCornerShape(50.dp),
        modifier= modifier
            .fillMaxWidth(0.9f)
            .height(50.dp)
    ){
        Text(
            text="GET STARTED",
            fontSize = 22.sp,
            color=Color.White
        )
    }
}
