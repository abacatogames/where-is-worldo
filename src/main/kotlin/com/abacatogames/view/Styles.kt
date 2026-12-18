package com.abacatogames.view

import kotlinx.css.Align
import kotlinx.css.Border
import kotlinx.css.BorderStyle
import kotlinx.css.BoxSizing
import kotlinx.css.Color
import kotlinx.css.CssBuilder
import kotlinx.css.Cursor
import kotlinx.css.Display
import kotlinx.css.FlexDirection
import kotlinx.css.FlexWrap
import kotlinx.css.FontStyle
import kotlinx.css.FontWeight
import kotlinx.css.JustifyContent
import kotlinx.css.LinearDimension
import kotlinx.css.Margin
import kotlinx.css.Padding
import kotlinx.css.TextAlign
import kotlinx.css.TextTransform
import kotlinx.css.alignItems
import kotlinx.css.animationDelay
import kotlinx.css.animationDuration
import kotlinx.css.animationFillMode
import kotlinx.css.animationName
import kotlinx.css.animationTimingFunction
import kotlinx.css.backgroundColor
import kotlinx.css.border
import kotlinx.css.borderWidth
import kotlinx.css.boxSizing
import kotlinx.css.caretColor
import kotlinx.css.color
import kotlinx.css.cursor
import kotlinx.css.display
import kotlinx.css.em
import kotlinx.css.flexDirection
import kotlinx.css.flexGrow
import kotlinx.css.flexShrink
import kotlinx.css.flexWrap
import kotlinx.css.fontFamily
import kotlinx.css.fontSize
import kotlinx.css.fontStyle
import kotlinx.css.fontWeight
import kotlinx.css.footer
import kotlinx.css.gap
import kotlinx.css.h1
import kotlinx.css.h2
import kotlinx.css.height
import kotlinx.css.justifyContent
import kotlinx.css.keyframes
import kotlinx.css.letterSpacing
import kotlinx.css.lineHeight
import kotlinx.css.margin
import kotlinx.css.marginBottom
import kotlinx.css.marginTop
import kotlinx.css.maxWidth
import kotlinx.css.minHeight
import kotlinx.css.opacity
import kotlinx.css.padding
import kotlinx.css.paddingBottom
import kotlinx.css.pct
import kotlinx.css.properties.FillMode
import kotlinx.css.properties.LineHeight
import kotlinx.css.properties.Timing
import kotlinx.css.properties.Transforms
import kotlinx.css.properties.s
import kotlinx.css.properties.translateX
import kotlinx.css.properties.translateY
import kotlinx.css.px
import kotlinx.css.rem
import kotlinx.css.textAlign
import kotlinx.css.textTransform
import kotlinx.css.transform
import kotlinx.css.vh
import kotlinx.css.vw
import kotlinx.css.width

private val space4px = 4.px
private val space6px = 6.px
private val space8px = 8.px
private val space12px = 12.px
private val space16px = 16.px
private val space24px = 24.px
private val space32px = 32.px
private val outline = Border(3.px, BorderStyle.solid, Color.blackBean)
private val hardShadow = "0 4px 0 #3d0c02"
private val mobileTileHeight = LinearDimension("clamp(38px, calc(9vw + 4px), 50px)")
private val mobileTinyTileHeight = LinearDimension("clamp(24px, 7.5vw, 30px)")
private val tinyTileHeight = LinearDimension("clamp(30px, 2.8vw, 40px)")
private val tinyTileWidth = LinearDimension("clamp(28px, 2vw, 38px)")
private val mobileTinyTileWidth = LinearDimension("clamp(22px, 6.5vw, 28px)")
private const val fontStack = "'Tiny5 Duo', ui-monospace, SFMono-Regular, Menlo, Consolas, 'Liberation Mono', monospace"

val styles = CssBuilder().apply {
    base()
    headerStyles()
    typography()
    formStyles()
    boardStyles()
    motion()
    detailsStyles()
    footerStyles()
    responsive()
}

private fun CssBuilder.base() {
    rule("@font-face") {
        fontFamily = "'Tiny5 Duo'"
        put("src", "url('/fonts/tiny5-duo.woff2') format('woff2')")
        put("font-weight", "400")
        put("font-display", "swap")
    }
    root {
        backgroundColor = Color.bgBrown
        put("background-image", "repeating-conic-gradient(${Color.bgBrown} 0 25%, ${Color.bgBrownDark} 0 50%)")
        put("background-size", "8px 8px")
        margin = Margin(0.px)
        padding = Padding(0.px)
    }
    rule("html") {
        height = 100.pct
        margin = Margin(0.px)
        padding = Padding(0.px)
    }
    rule("body") {
        display = Display.flex
        flexDirection = FlexDirection.column
        alignItems = Align.center
        fontFamily = fontStack
        fontSize = 1.25.rem
        put("font-synthesis", "none")
        margin = Margin(0.px)
        padding = Padding(space32px)
        minHeight = 100.vh
        boxSizing = BoxSizing.borderBox
    }
    rule(".container") {
        display = Display.flex
        flexDirection = FlexDirection.column
        flexGrow = 1.0
        maxWidth = 1280.px
        width = 100.pct
        margin = Margin(0.px)
        textAlign = TextAlign.center
    }
}

private fun CssBuilder.headerStyles() {
    rule(".site-header") {
        display = Display.flex
        alignItems = Align.center
        justifyContent = JustifyContent.center
        gap = space16px
        padding = Padding(space8px)
    }
    rule(".mascot") {
        height = LinearDimension("calc(3 * $tinyTileHeight + 2 * $space8px + 0.3vw)")
        width = LinearDimension.auto
        put("filter", "drop-shadow($hardShadow)")
        put("image-rendering", "pixelated")
    }
}

private fun CssBuilder.typography() {
    h1 {
        fontSize = clamp(2.25.rem, 6.vw, 3.25.rem)
        fontWeight = FontWeight.bold
        marginBottom = space16px
        color = Color.blackBean
    }
    h2 {
        fontSize = clamp(1.3.rem, 3.1.vw, 1.7.rem)
        lineHeight = LineHeight("1.4")
        fontWeight = FontWeight.bold
        margin = Margin(LinearDimension.auto, LinearDimension.auto, space24px)
        maxWidth = 36.rem
        color = Color.blackBean
    }
    rule(".won") {
        color = Color.winGreen
    }
    rule(".lost") {
        color = Color.lossBrick
    }
    rule(".invalid") {
        color = Color.lossBrick
    }
}

private fun CssBuilder.formStyles() {
    rule("form") {
        display = Display.flex
        justifyContent = JustifyContent.center
        gap = space8px
        marginBottom = space24px
    }
    rule(".form-slot") {
        minHeight = 48.px
        paddingBottom = 15.px
    }
    rule("input[type=text]") {
        flexGrow = 1.0
        padding = Padding(space12px)
        fontFamily = fontStack
        fontWeight = FontWeight.bold
        fontSize = 25.px
        letterSpacing = space8px
        width = 100.pct
        maxWidth = 420.px
        border = outline
        put("box-shadow", hardShadow)
        backgroundColor = Color.cafeNoir
        color = Color("#d7dadc")
        caretColor = Color.indianYellow
        textAlign = TextAlign.center
        textTransform = TextTransform.uppercase
    }
    rule("input[type=text]:focus-visible") {
        put("outline", "3px solid #e3a857")
        put("outline-offset", "2px")
    }
    rule("input[type=text]::placeholder") {
        color = Color.mutedTan
        letterSpacing = space4px
    }
}

private fun CssBuilder.boardStyles() {
    rule(".board") {
        display = Display.flex
        flexDirection = FlexDirection.column
        gap = space8px
        width = 100.pct
        maxWidth = 1280.px
    }
    rule(".row") {
        display = Display.flex
        gap = space6px
        width = 100.pct
        justifyContent = JustifyContent.center
        alignItems = Align.center
        paddingBottom = 0.1.vw
    }
    rule(".row.slide") {
        animationDuration = 0.5.s
        animationName = "slide-in"
        animationTimingFunction = Timing.easeInOut
    }
    rule(".tile") {
        display = Display.flex
        justifyContent = JustifyContent.center
        alignItems = Align.center
        width = clamp(58.px, 4.vw, 68.px)
        height = clamp(60.px, 4.8.vw, 70.px)
        fontWeight = FontWeight.bold
        fontSize = clamp(16.px, 2.9.vw, 29.px)
        boxSizing = BoxSizing.borderBox
        border = outline
        backgroundColor = Color.cafeNoir
        color = Color.white
        textTransform = TextTransform.uppercase
        put("box-shadow", hardShadow)
    }
    rule(".tile.slide") {
        animationName = "slide-in"
        animationDuration = 0.4.s
        animationTimingFunction = Timing.easeInOut
        animationFillMode = FillMode.forwards
    }
    (1..41).forEach { i ->
        rule(".tile:nth-child($i)") {
            animationDelay = (i * 0.03).s
        }
    }
    rule(".tile.hint") {
        backgroundColor = Color.indianYellow
        color = Color.blackBean
        fontSize = 13.px
        lineHeight = LineHeight("1.15")
    }
    rule(".tile.correct") {
        backgroundColor = Color.correctGuess
    }
    rule(".tile.absent") {
        backgroundColor = Color.cafeNoir
    }
    rule(".tile.tiny") {
        width = tinyTileWidth
        height = tinyTileHeight
        fontSize = LinearDimension("calc(0.55 * $tinyTileWidth)")
        borderWidth = 2.px
        put("box-shadow", "0 3px 0 ${Color.blackBean}")
        put("text-shadow", "2px 2px 0 ${Color.blackBean}")
    }
}

private fun CssBuilder.motion() {
    keyframes("slide-in") {
        from {
            val tsf = Transforms()
            tsf.translateX(40.pct)
            tsf.translateY((-6).px)
            transform = tsf
            opacity = 0.0
        }
        to {
            val tsf = Transforms()
            tsf.translateX(0.px)
            tsf.translateY(0.px)
            transform = tsf
            opacity = 1.0
        }
    }
    keyframes("banner-in") {
        from {
            val tsf = Transforms()
            tsf.translateY(8.px)
            transform = tsf
            opacity = 0.0
        }
        to {
            val tsf = Transforms()
            tsf.translateY(0.px)
            transform = tsf
            opacity = 1.0
        }
    }
    rule(".banner") {
        display = Display.inlineFlex
        alignItems = Align.center
        justifyContent = JustifyContent.center
        margin = Margin(space32px, LinearDimension.auto, 0.px)
        padding = Padding(space12px, space32px)
        border = outline
        put("box-shadow", hardShadow)
        color = Color.white
        fontWeight = FontWeight.bold
        fontSize = 25.px
        letterSpacing = 2.px
        put("text-shadow", "3px 3px 0 ${Color.blackBean}")
        animationName = "banner-in"
        animationDuration = 0.5.s
        animationTimingFunction = Timing.easeInOut
        animationFillMode = FillMode.forwards
    }
    rule(".banner-won") {
        backgroundColor = Color.correctGuess
    }
    rule(".banner-lost") {
        backgroundColor = Color.lossBrick
    }
}

private fun CssBuilder.detailsStyles() {
    rule("details") {
        backgroundColor = Color("rgba(61, 12, 2, 0.06)")
        border = outline
        put("box-shadow", "inset 0 0 0 3px ${Color.indianYellow}, $hardShadow")
        padding = Padding(space8px, space12px)
        maxWidth = 40.rem
        width = 100.pct
        margin = Margin(space24px, LinearDimension.auto)
        boxSizing = BoxSizing.borderBox
    }
    rule("details:not([open])") {
        width = LinearDimension.fitContent
        padding = Padding(space4px, space8px)
    }
    rule("summary") {
        cursor = Cursor.pointer
        padding = Padding(space8px)
    }
    rule("summary:focus-visible") {
        put("outline", "3px solid #e3a857")
        put("outline-offset", "2px")
    }
    rule(".details") {
        padding = Padding(space8px)
        fontSize = 0.9.em
        lineHeight = LineHeight("1.5")
        color = Color.blackBean
        textAlign = TextAlign.left
    }
    rule(".details.notes") {
        fontSize = 0.75.em
        fontStyle = FontStyle.italic
    }
    rule(".details.title") {
        fontSize = 1.05.em
        textAlign = TextAlign.center
    }
}

private fun CssBuilder.footerStyles() {
    footer {
        fontSize = 1.em
        color = Color.blackBean
        textAlign = TextAlign.center
        width = 100.pct
        marginTop = LinearDimension.auto
        padding = Padding(space16px, 0.px)
    }
}

private fun CssBuilder.responsive() {
    media("(max-width: 900px)") {
        rule(".row") {
            flexWrap = FlexWrap.wrap
            gap = space4px
            padding = Padding(space4px)
            backgroundColor = Color("rgba(61, 12, 2, 0.08)")
        }
        rule(".tile") {
            flexShrink = 0.0
        }
        rule(".board") {
            gap = space12px
        }
        rule(".site-header .row") {
            backgroundColor = Color.transparent
            padding = Padding(0.px)
            flexWrap = FlexWrap.nowrap
        }
        rule(".mascot") {
            height = LinearDimension("calc(3 * $tinyTileHeight + 2 * $space12px)")
        }
    }
    media("(max-width: 600px)") {
        rule("body") {
            padding = Padding(space16px)
        }
        rule(".tile") {
            width = clamp(32.px, 8.5.vw, 44.px)
            height = mobileTileHeight
            fontSize = clamp(15.px, 5.vw, 20.px)
            borderWidth = 2.px
        }
        rule(".tile.tiny") {
            width = mobileTinyTileWidth
            fontSize = LinearDimension("calc(0.55 * $mobileTinyTileWidth)")
            height = mobileTinyTileHeight
        }
        rule(".site-header .board") {
            gap = space6px
        }
        rule(".mascot") {
            height = LinearDimension("calc(3 * $mobileTinyTileHeight + 2 * $space6px)")
        }
        rule(".tile.hint") {
            width = clamp(40.px, 11.vw, 52.px)
            height = mobileTileHeight
            fontSize = 9.px
            lineHeight = LineHeight("1")
        }
        rule("form") {
            width = 100.pct
        }
        rule("input[type=text]") {
            letterSpacing = 2.px
            fontSize = 22.px
            width = 100.pct
        }
        rule(".site-header") {
            gap = space8px
        }
    }
    media("(prefers-reduced-motion: reduce)") {
        rule(".tile.slide, .row.slide, .banner") {
            put("animation", "none")
        }
    }
}

private val Color.Companion.cafeNoir: Color
    get() = Color("#4b3621")

private val Color.Companion.correctGuess: Color
    get() = Color("#538d4e")

private val Color.Companion.blackBean: Color
    get() = Color("#3d0c02")

private val Color.Companion.indianYellow: Color
    get() = Color("#e3a857")

private val Color.Companion.bgBrown: Color
    get() = Color("#c19a6b")

private val Color.Companion.winGreen: Color
    get() = Color("#3f6f3a")

private val Color.Companion.lossBrick: Color
    get() = Color("#8c2f1b")

private val Color.Companion.mutedTan: Color
    get() = Color("#a88a63")

private val Color.Companion.bgBrownDark: Color
    get() = Color("#b98f5f")
