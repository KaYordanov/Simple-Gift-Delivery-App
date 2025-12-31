CREATE DATABASE giftsdb;
USE giftsdb;

ALTER TABLE elves RENAME COLUMN skill_lever TO skill_level;

ALTER TABLE gifts MODIFY created_at DATETIME NOT NULL;

DELETE FROM deliveries where id = 2;


