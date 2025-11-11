ALTER TABLE product
DROP COLUMN price,
ADD date_created DATE;

ALTER TABLE comment
RENAME COLUMN comment to message,
ADD date_added DATE;
