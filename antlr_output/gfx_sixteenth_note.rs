fn window_conf() -> macroquad::window::Conf {
    macroquad::window::Conf {
        window_title: "gfx_sixteenth_note".to_owned(),
        window_width: 1152,
        window_height: 648,
        window_resizable: false,
        fullscreen: false,
        ..Default::default()
    }
}

#[macroquad::main(window_conf)]
async fn main() {
    let gfx_start_time = macroquad::time::get_time();

    loop {
        macroquad::window::clear_background(macroquad::color::DARKBLUE);

        macroquad::shapes::draw_ellipse(
            576.0f32,
            324.0f32,
            6.98f32,
            4.39f32,
            332.0f32,
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_rectangle(
            581.28f32,
            284.51f32,
            1.22f32,
            37.61f32,
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(581.28f32, 284.51f32),
            macroquad::math::Vec2::new(585.5f32, 288.01f32),
            macroquad::math::Vec2::new(585.5f32, 293.01f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(581.28f32, 284.51f32),
            macroquad::math::Vec2::new(585.5f32, 293.01f32),
            macroquad::math::Vec2::new(581.28f32, 290.01f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(585.5f32, 288.01f32),
            macroquad::math::Vec2::new(589.78f32, 292.01f32),
            macroquad::math::Vec2::new(589.28f32, 296.01f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(585.5f32, 288.01f32),
            macroquad::math::Vec2::new(589.28f32, 296.01f32),
            macroquad::math::Vec2::new(585.5f32, 293.01f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(589.78f32, 292.01f32),
            macroquad::math::Vec2::new(592.48f32, 299.51f32),
            macroquad::math::Vec2::new(589.28f32, 296.01f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(581.28f32, 293.51f32),
            macroquad::math::Vec2::new(585.5f32, 297.01f32),
            macroquad::math::Vec2::new(585.5f32, 302.01f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(581.28f32, 293.51f32),
            macroquad::math::Vec2::new(585.5f32, 302.01f32),
            macroquad::math::Vec2::new(581.28f32, 299.01f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(585.5f32, 297.01f32),
            macroquad::math::Vec2::new(589.78f32, 301.51f32),
            macroquad::math::Vec2::new(589.28f32, 305.51f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(585.5f32, 297.01f32),
            macroquad::math::Vec2::new(589.28f32, 305.51f32),
            macroquad::math::Vec2::new(585.5f32, 302.01f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(589.78f32, 301.51f32),
            macroquad::math::Vec2::new(592.48f32, 307.01f32),
            macroquad::math::Vec2::new(591.18f32, 310.01f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(589.78f32, 301.51f32),
            macroquad::math::Vec2::new(591.18f32, 310.01f32),
            macroquad::math::Vec2::new(589.28f32, 305.51f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(592.48f32, 307.01f32),
            macroquad::math::Vec2::new(592.98f32, 313.01f32),
            macroquad::math::Vec2::new(590.48f32, 319.01f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(592.48f32, 307.01f32),
            macroquad::math::Vec2::new(590.48f32, 319.01f32),
            macroquad::math::Vec2::new(591.18f32, 310.01f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );

        if macroquad::time::get_time() - gfx_start_time >= 6.250 {
            break;
        }

        macroquad::window::next_frame().await;
    }
}
