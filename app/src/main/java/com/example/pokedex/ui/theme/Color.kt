import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
public data class PokedexColors(
    val primary: Color,
    val background: Color,
    val backgroundLight: Color,
    val backgroundDark: Color,
    val absoluteWhite: Color,
    val absoluteBlack: Color,
    val white: Color,
    val white12: Color,
    val white56: Color,
    val white70: Color,
    val black: Color,
    val gray21: Color,
    val bug: Color,
    val dark: Color,
    val dragon: Color,
    val electric: Color,
    val fairy: Color,
    val fire: Color,
    val fighting: Color,
    val flying: Color,
    val ghost: Color,
    val steel: Color,
    val ice: Color,
    val poison: Color,
    val psychic: Color,
    val rock: Color,
    val water: Color,
    val grass: Color,
    val ground: Color,
    val orange: Color,
    val green: Color,
    val blue: Color,
) {

    public companion object {
        /**
         * Provides the default colors for the light mode of the app.
         *
         * @return A [PokedexColors] instance holding our color palette.
         */
        @Composable
        public fun defaultLightColors(): PokedexColors = PokedexColors(
            primary = colorPrimary,
            background = background,
            backgroundLight = background800,
            backgroundDark = background900,
            absoluteWhite = white,
            absoluteBlack = black,
            white = white,
            white12 = white12,
            white56 = white56,
            white70 = white70,
            black = black,
            gray21 = gray21,
            bug = bug,
            dark = dark,
            dragon = dragon,
            electric = electric,
            fairy = fairy,
            fire = fire,
            fighting = fighting,
            flying = flying,
            ghost = ghost,
            steel = steel,
            ice = ice,
            poison = poison,
            psychic = psychic,
            rock = rock,
            water = water,
            grass = grass,
            ground = ground,
            orange = orange,
            green = green,
            blue = blue,
        )
    }
}

val colorPrimary = Color(0xFFD53A47)
val colorPrimaryDark = Color(0xFFD53A47)
val colorAccent = Color(0xFFD53A47)

val bug = Color(0xFF179A55)
val dark = Color(0xFF040706)
val dragon = Color(0xFF378A94)
val electric = Color(0xFFE0E64B)
val fairy = Color(0xFF9E1A44)
val fire = Color(0xFFB22328)
val flying = Color(0xFF90B1C5)
val ghost = Color(0xFF363069)
val ice = Color(0xFF7ECFF2)
val poison = Color(0xFF642785)
val psychic = Color(0xFFAC296B)
val rock = Color(0xFF4B190E)
val steel = Color(0xFF5C756D)
val water = Color(0xFF2648DC)
val orange = Color(0xFFFFA726)
val green = Color(0xFF388E3C)
val fighting = Color(0xFF9F422A)
val grass = Color(0xFF007C42)
val ground = Color(0xFFAD7235)
val blue = Color(0xFF0091EA)

val background = Color(0xFFF4EBF4)
val background800 = Color(0xFFD0C7C7)
val background900 = Color(0xFFFFFFFF)
val gray21 = Color(0xFFB1A5A5)
val white12 = Color(0x1F000000) // alpha included
val white56 = Color(0x8F000000)
val white70 = Color(0xB3000000)
val white93 = Color(0xED000000)
val white = Color(0xFFFFFFFF)
val black = Color(0xFF000000)