package com.deadzone.cs2mobile

import com.badlogic.gdx.ApplicationAdapter
import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.GL20
import com.badlogic.gdx.graphics.PerspectiveCamera
import com.badlogic.gdx.graphics.g3d.Environment
import com.badlogic.gdx.graphics.g3d.Model
import com.badlogic.gdx.graphics.g3d.ModelBatch
import com.badlogic.gdx.graphics.g3d.ModelInstance
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute
import com.badlogic.gdx.graphics.g3d.environment.DirectionalLight
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder
import com.badlogic.gdx.graphics.VertexAttributes
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.math.Vector3

/**
 * Initial 3D sandbox. This is a technical foundation, not a finished CS2 clone.
 * Replace the greybox geometry with original/licensed Dust2-inspired assets.
 */
class Game3D : ApplicationAdapter() {
    private lateinit var camera: PerspectiveCamera
    private lateinit var batch: ModelBatch
    private lateinit var environment: Environment
    private val models = mutableListOf<Model>()
    private val world = mutableListOf<ModelInstance>()

    override fun create() {
        batch = ModelBatch()
        camera = PerspectiveCamera(67f, Gdx.graphics.width.toFloat(), Gdx.graphics.height.toFloat())
        camera.position.set(0f, 5.5f, 12f)
        camera.lookAt(0f, 0f, 0f)
        camera.near = 0.1f
        camera.far = 180f
        camera.update()

        environment = Environment().apply {
            set(ColorAttribute(ColorAttribute.AmbientLight, 0.72f, 0.72f, 0.72f, 1f))
            add(DirectionalLight().set(0.9f, 0.9f, 0.85f, -1f, -0.8f, -0.3f))
        }

        val builder = ModelBuilder()
        fun box(x: Float, y: Float, z: Float, w: Float, h: Float, d: Float, color: Color) {
            val model = builder.createBox(
                w, h, d,
                com.badlogic.gdx.graphics.g3d.Material(ColorAttribute.createDiffuse(color)),
                (VertexAttributes.Usage.Position or VertexAttributes.Usage.Normal).toLong()
            )
            models += model
            world += ModelInstance(model).apply { transform.setToTranslation(x, y, z) }
        }

        // Greybox arena: central lane and two simple site markers.
        box(0f, -0.25f, 0f, 28f, 0.5f, 28f, Color(0.48f, 0.43f, 0.34f, 1f))
        box(-8f, 1f, -5f, 5f, 2f, 8f, Color(0.68f, 0.58f, 0.42f, 1f))
        box(8f, 1f, 5f, 5f, 2f, 8f, Color(0.68f, 0.58f, 0.42f, 1f))
        box(0f, 1f, -11f, 28f, 2f, 1f, Color(0.58f, 0.49f, 0.37f, 1f))
        box(0f, 1f, 11f, 28f, 2f, 1f, Color(0.58f, 0.49f, 0.37f, 1f))
    }

    override fun render() {
        Gdx.gl.glViewport(0, 0, Gdx.graphics.width, Gdx.graphics.height)
        Gdx.gl.glClearColor(0.18f, 0.22f, 0.25f, 1f)
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT or GL20.GL_DEPTH_BUFFER_BIT)
        camera.update()
        batch.begin(camera)
        world.forEach { batch.render(it, environment) }
        batch.end()
    }

    override fun resize(width: Int, height: Int) {
        camera.viewportWidth = width.toFloat()
        camera.viewportHeight = height.toFloat()
        camera.update()
    }

    override fun dispose() {
        batch.dispose()
        models.forEach { it.dispose() }
    }
}
