package com.snake.juego;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.ArrayList;

public class SnakeJuego extends ApplicationAdapter {
    ShapeRenderer shape;
    BitmapFont font;
    SpriteBatch batch;
    ArrayList<int[]> snake = new ArrayList<>();
    int dirX = 1, dirY = 0;
    int foodX = 10, foodY = 10;
    float timer = 0;
    int score = 0;
    boolean GameOver = false;
    int CELL = 20;


    @Override
    public void create() {
        shape = new ShapeRenderer();
        batch = new SpriteBatch();
        font = new BitmapFont();
        font.getData().setScale(1.5f);
        snake.add(new int[]{10, 10});
        snake.add(new int[]{9, 10});
        snake.add(new int[]{8, 10});
        spawnFood();


    }

    void spawnFood() {
        foodX = (int) (Math.random() * 30);
        foodY = (int) (Math.random() * 30);

    }


    @Override
    public void render() {
        if (Gdx.input.isKeyPressed(Input.Keys.UP) && dirY != -1) {
            dirX = 0;
            dirY = 1;

        }
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN) && dirY != 1) {
            dirX = 0;
            dirY = -1;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT) && dirX != 1) {
            dirX = -1;
            dirY = 0;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT) && dirX != -1) {
            dirX = 1;
            dirY = 0;

        }
        if (GameOver && Gdx.input.isKeyPressed(Input.Keys.SPACE)) {
            snake.clear();
            snake.add(new int[]{10, 10});
            snake.add(new int[]{9, 10});
            snake.add(new int[]{8, 10});
            dirX = 1;
            dirY = 0;
            score = 0;
            GameOver = false;

        }
        timer += Gdx.graphics.getDeltaTime();
        if (timer > 0.08F && !GameOver) {
            timer = 0;
            int[] head = snake.get(0);
            int newX = head[0] + dirX;
            int newY = head[1] + dirY;
            if (newX < 0 || newX >= 32 || newY < 0 || newY >= 32) {
                GameOver = true;
            }
            for (int[] p : snake) {
                if (p[0] == newX && p[1] == newY)
                    GameOver = true;
            }


            if (!GameOver) {
                snake.add(0, new int[]{newX, newY});
                if (newX == foodX && newY == foodY) {
                    score++;
                    spawnFood();

                } else
                    snake.remove(snake.size() - 1);


            }


        }
        ScreenUtils.clear(0, 0, 0, 1);
        shape.begin(ShapeRenderer.ShapeType.Filled);
        shape.setColor(1, 0, 1, 1);
        shape.rect(foodX * CELL, foodY * CELL, CELL, CELL);
        shape.setColor(1, 1, 0, 1);
        for (int[] p : snake) shape.rect(p[0] * CELL, p[1] * CELL, CELL - 2, CELL - 2);
        shape.end();
        if (GameOver){
            batch.begin();
            font.setColor(1,1,1,1);
            font.draw(batch, "GAME OVER", 200,350);
            font.draw(batch,"Puntos: " + score, 220, 300);
            font.draw(batch,"Presiona la tecla 'Espacio' para seguir jugando",180,150);
            batch.end();
        }


    }

    public void dispose() {
        shape.dispose();
        batch.dispose();
        font.dispose();
    }

}
