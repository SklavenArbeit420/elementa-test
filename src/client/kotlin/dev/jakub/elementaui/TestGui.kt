package dev.jakub.elementaui

import gg.essential.elementa.ElementaVersion
import gg.essential.elementa.UIComponent
import gg.essential.elementa.WindowScreen
import gg.essential.elementa.components.*
import gg.essential.elementa.constraints.*
import gg.essential.elementa.constraints.animation.Animations
import gg.essential.elementa.dsl.*
import gg.essential.elementa.state.BasicState
import java.awt.Color

class TestGui : WindowScreen(ElementaVersion.V2) {
    
    companion object {
        private val CONTAINER_COLOR = Color(255, 255, 255, 150)
        private val BORDER_COLOR = Color(255, 255, 255, 180)
        private val ICON_BG_COLOR = Color(255, 255, 255, 50)
        private val ICON_HOVER_COLOR = Color(255, 255, 255, 100)
        private val BUTTON_HOVER_COLOR = Color(255, 255, 255, 30)
        private val TEXT_COLOR = Color(0, 0, 0, 255)
        
        private const val CONTAINER_WIDTH = 280f
        private const val CONTAINER_HEIGHT = 130f
        private const val BUTTON_WIDTH = 200f
        private const val BUTTON_HEIGHT = 30f
        private const val ICON_SIZE = 24f
        private const val ICON_SPACING = 8f

        private const val TITLE_Y = 10f
        private const val BUTTON_Y = 45f
        private const val ICON_Y = 85f
        
        private const val ANIMATION_TIME = 0.15f
        private const val TEXT_FADE_TIME = 0.2f

        private val CATEGORIES = listOf(
            "MCREAL",
            "Cosmetics",
            "NRC+",
            "Emotes",
            "Friends"
        )
    }
    
    private lateinit var buttonTextState: BasicState<String>
    private lateinit var buttonTextComponent: UIText
    
    init {
        setupContainer()
    }
    
    private fun setupContainer() {
        val container = createContainer()
        createTitle(container)
        createModMenuButton(container)
        createIconRow(container)
    }
    
    private fun createContainer(): UIBlock {
        return UIBlock(CONTAINER_COLOR).constrain {
            x = CenterConstraint()
            y = CenterConstraint()
            width = CONTAINER_WIDTH.pixels()
            height = CONTAINER_HEIGHT.pixels()
        } childOf window
    }
    
    private fun createTitle(container: UIComponent) {
        UIText("ELEMENTA", shadow = false).constrain {
            x = CenterConstraint()
            y = TITLE_Y.pixels()
            color = TEXT_COLOR.toConstraint()
            textScale = 1.4.pixels()
        } childOf container
    }
    
    private fun createModMenuButton(container: UIComponent) {
        buttonTextState = BasicState("MOD MENU")
        
        val button = UIBlock(Color(0, 0, 0, 0)).constrain {
            x = CenterConstraint()
            y = BUTTON_Y.pixels()
            width = BUTTON_WIDTH.pixels()
            height = BUTTON_HEIGHT.pixels()
        }.apply {
            setupButtonHover(this)
            addBorder(this, BORDER_COLOR)
        } childOf container
        
        buttonTextComponent = UIText("MOD MENU", shadow = false).bindText(buttonTextState).constrain {
            x = CenterConstraint()
            y = CenterConstraint()
            color = TEXT_COLOR.toConstraint()
            textScale = 1.4.pixels()
        } childOf button
    }
    
    private fun setupButtonHover(button: UIBlock) {
        button.onMouseEnter {
            animate {
                setColorAnimation(Animations.OUT_EXP, ANIMATION_TIME, BUTTON_HOVER_COLOR.toConstraint())
            }
        }.onMouseLeave {
            animate {
                setColorAnimation(Animations.OUT_EXP, ANIMATION_TIME, Color(0, 0, 0, 0).toConstraint())
            }
        }
    }
    
    private fun createIconRow(container: UIComponent) {
        val totalWidth = calculateIconRowWidth()
        val startX = (CONTAINER_WIDTH - totalWidth) / 2
        
        var currentX = startX
        CATEGORIES.forEach { categoryName ->
            createIconBox(container, currentX, categoryName)
            currentX += ICON_SIZE + ICON_SPACING
        }
    }
    
    private fun calculateIconRowWidth(): Float {
        return (ICON_SIZE * CATEGORIES.size) + (ICON_SPACING * (CATEGORIES.size - 1))
    }
    
    private fun createIconBox(container: UIComponent, x: Float, categoryName: String) {
        val iconContainer = createIconContainer(x, ICON_Y, ICON_SIZE)
        
        iconContainer.apply {
            setupIconHover(this, categoryName)
            addHorizontalBorder(this, BORDER_COLOR)
        } childOf container
    }
    
    private fun setupIconHover(iconContainer: UIBlock, categoryName: String) {
        iconContainer.onMouseEnter {
            animate {
                setColorAnimation(Animations.OUT_EXP, ANIMATION_TIME, ICON_HOVER_COLOR.toConstraint())
            }
            animateTextChange(categoryName)
        }.onMouseLeave {
            animate {
                setColorAnimation(Animations.OUT_EXP, ANIMATION_TIME, ICON_BG_COLOR.toConstraint())
            }
            animateTextChange("MOD MENU")
        }
    }
    
    private fun animateTextChange(newText: String) {
        val fadeOutAnimation = buttonTextComponent.makeAnimation().apply {
            setColorAnimation(
                Animations.OUT_EXP,
                TEXT_FADE_TIME / 2,
                Color(TEXT_COLOR.red, TEXT_COLOR.green, TEXT_COLOR.blue, 0).toConstraint()
            )
            onComplete {
                buttonTextState.set(newText)
                buttonTextComponent.animate {
                    setColorAnimation(
                        Animations.OUT_EXP,
                        TEXT_FADE_TIME / 2,
                        TEXT_COLOR.toConstraint()
                    )
                }
            }
        }
        fadeOutAnimation.begin()
    }
    
    private fun createIconContainer(x: Float, y: Float, size: Float): UIBlock {
        return UIBlock(ICON_BG_COLOR).constrain {
            this.x = x.pixels()
            this.y = y.pixels()
            width = size.pixels()
            height = size.pixels()
        }
    }
    
    private fun addBorder(component: UIComponent, color: Color) {
        createBorderLine(component, color, 0f, 0f, 100f, 1f, true) // Oben
        createBorderLine(component, color, 0f, 99f, 100f, 1f, true) // Unten
        createBorderLine(component, color, 0f, 0f, 1f, 100f, false) // Links
        createBorderLine(component, color, 99f, 0f, 1f, 100f, false) // Rechts
    }
    
    private fun addHorizontalBorder(component: UIComponent, color: Color) {
        createBorderLine(component, color, 0f, 0f, 100f, 1f, true) // Oben
        createBorderLine(component, color, 0f, 99f, 100f, 1f, true) // Unten
    }
    
    private fun createBorderLine(
        component: UIComponent,
        color: Color,
        x: Float,
        y: Float,
        width: Float,
        height: Float,
        isHorizontal: Boolean
    ) {
        UIBlock(color).constrain {
            this.x = if (isHorizontal) x.pixels() else x.percent()
            this.y = if (isHorizontal) y.percent() else y.pixels()
            this.width = if (isHorizontal) width.percent() else width.pixels()
            this.height = if (isHorizontal) height.pixels() else height.percent()
        } childOf component
    }
}
