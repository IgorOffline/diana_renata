fn window_conf() -> macroquad::window::Conf {
    macroquad::window::Conf {
        window_title: "gfx_eighth_note".to_owned(),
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
            290.51f32,
            1.22f32,
            31.61f32,
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(581.28f32, 290.51f32),
            macroquad::math::Vec2::new(585.5f32, 294.51f32),
            macroquad::math::Vec2::new(585.5f32, 302.51f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(581.28f32, 290.51f32),
            macroquad::math::Vec2::new(585.5f32, 302.51f32),
            macroquad::math::Vec2::new(581.28f32, 298.51f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(585.5f32, 294.51f32),
            macroquad::math::Vec2::new(589.5f32, 299.51f32),
            macroquad::math::Vec2::new(589.0f32, 307.01f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(585.5f32, 294.51f32),
            macroquad::math::Vec2::new(589.0f32, 307.01f32),
            macroquad::math::Vec2::new(585.5f32, 302.51f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(589.5f32, 299.51f32),
            macroquad::math::Vec2::new(592.5f32, 305.51f32),
            macroquad::math::Vec2::new(591.0f32, 312.01f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(589.5f32, 299.51f32),
            macroquad::math::Vec2::new(591.0f32, 312.01f32),
            macroquad::math::Vec2::new(589.0f32, 307.01f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(592.5f32, 305.51f32),
            macroquad::math::Vec2::new(593.0f32, 311.51f32),
            macroquad::math::Vec2::new(590.5f32, 318.51f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(592.5f32, 305.51f32),
            macroquad::math::Vec2::new(590.5f32, 318.51f32),
            macroquad::math::Vec2::new(591.0f32, 312.01f32),
            macroquad::color::Color::from_hex(0xCDD6F4),
        );

        if macroquad::time::get_time() - gfx_start_time >= 6.250 {
            break;
        }

        macroquad::window::next_frame().await;
    }
}
