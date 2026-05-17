-- 1. Inserir os Gêneros (tb_genre)
INSERT INTO tb_genre (id, name) VALUES (1, 'Strategy');
INSERT INTO tb_genre (id, name) VALUES (2, 'Action');
INSERT INTO tb_genre (id, name) VALUES (3, 'Adventure');

-- 2. Inserir as Plataformas (tb_platform)
INSERT INTO tb_platform (id, name) VALUES (1, 'PC');
INSERT INTO tb_platform (id, name) VALUES (2, 'PlayStation 4');
INSERT INTO tb_platform (id, name) VALUES (3, 'Nintendo Switch');

-- 3. Inserir os Jogos de Exemplo (tb_game)
-- Jogo 1: Zelda (Aparece no print do endpoint GET /games/{id})
INSERT INTO tb_game (id, title, description, release_date, rating, genre_id, platform_id, cover_url, backdrop_url, in_wishlist)
VALUES (1, 'The Legend of Zelda: Tears of the Kingdom', 'An epic adventure ...', '2023-05-12', 9.5, 3, 3, 'https://images.igdb.com/igdb/image/upload/t_cover_big/co5vmg.jpg', 'https://images.igdb.com/igdb/image/upload/t_screenshot_big/sc9wvl.jpg', true);

-- Jogo 2: Age of Empires IV (Aparece no print do endpoint GET /games e na tela do Front)
INSERT INTO tb_game (id, title, description, release_date, rating, genre_id, platform_id, cover_url, backdrop_url, in_wishlist)
VALUES (20, 'Age of Empires IV', 'Great strategy game set in the medieval era.', '2021-10-28', 8.3, 1, 1, 'https://images.igdb.com/igdb/image/upload/t_cover_big/co3m79.jpg', 'https://images.igdb.com/igdb/image/upload/t_screenshot_big/sc8f2a.jpg', false);

-- Jogo 3: Civilization VI (Aparece no print da tela de jogos de Estratégia do PC)
INSERT INTO tb_game (id, title, description, release_date, rating, genre_id, platform_id, cover_url, backdrop_url, in_wishlist)
VALUES (21, 'Civilization VI', 'Turn-based strategy game where you build an empire to stand the test of time.', '2016-10-21', 9.0, 1, 1, 'https://images.igdb.com/igdb/image/upload/t_cover_big/co1r7h.jpg', 'https://images.igdb.com/igdb/image/upload/t_screenshot_big/sc7g1b.jpg', false);

-- Jogo 4: God of War Ragnarök (Aparece no print do primeiro slide)
INSERT INTO tb_game (id, title, description, release_date, rating, genre_id, platform_id, cover_url, backdrop_url, in_wishlist)
VALUES (2, 'God of War Ragnarök', 'Kratos and Atreus embark on an epic journey through the Nine Realms to prevent Ragnarök.', '2022-11-09', 9.4, 2, 2, 'https://images.igdb.com/igdb/image/upload/t_cover_big/co5860.jpg', 'https://images.igdb.com/igdb/image/upload/t_screenshot_big/sc5a1b.jpg', false);