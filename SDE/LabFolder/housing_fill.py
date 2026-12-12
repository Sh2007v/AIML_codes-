# import sqlite3
# import pandas as pd

# df = pd.read_csv("housing.csv")              # 1. read the CSV
# conn = sqlite3.connect("mydata.db")          # 2. create/open the database file
# df.to_sql("housing", conn, if_exists="replace", index=False)   # 3. write it as a table
# conn.close()

# import csv
# import sqlite3
# import pandas as pd

# COLS = ["LotArea", "Bedrooms", "Bathrooms", "SalePrice"]


# def show(title, query, conn, params=()):
#     print(f"\n=== {title} ===")
#     print(pd.read_sql_query(query, conn, params=params).to_string(index=False, na_rep="NULL"))


# conn = sqlite3.connect("housing.db")
# cur = conn.cursor()

# # ---------------------------------------------------------------
# # 1. Store the complete data in the database
# #    housing_raw : the data exactly as given (gaps are NULL)
# #    housing     : the complete data (gaps filled, see housing_fill.py)
# # ---------------------------------------------------------------
# cur.execute("DROP TABLE IF EXISTS housing_raw")
# cur.execute("""CREATE TABLE housing_raw (
#     id INTEGER PRIMARY KEY AUTOINCREMENT,
#     LotArea INTEGER, Bedrooms INTEGER, Bathrooms INTEGER, SalePrice INTEGER)""")
# with open("housing.csv", newline="") as f:
#     rows = [tuple(int(r[c]) if r[c].strip() else None for c in COLS)
#             for r in csv.DictReader(f)]
# cur.executemany("INSERT INTO housing_raw (LotArea, Bedrooms, Bathrooms, SalePrice) "
#                 "VALUES (?,?,?,?)", rows)


# def median(col):
#     return round(cur.execute(f"""
#         SELECT AVG({col}) FROM (
#             SELECT {col} FROM housing_raw WHERE {col} IS NOT NULL ORDER BY {col}
#             LIMIT  2 - (SELECT COUNT({col}) FROM housing_raw) % 2
#             OFFSET (SELECT (COUNT({col}) - 1) / 2 FROM housing_raw))""").fetchone()[0])


# fill_lot, fill_price = median("LotArea"), median("SalePrice")
# fill_bath = cur.execute("""SELECT Bathrooms FROM housing_raw WHERE Bathrooms IS NOT NULL
#     GROUP BY Bathrooms ORDER BY COUNT(*) DESC, Bathrooms LIMIT 1""").fetchone()[0]

# cur.execute("DROP TABLE IF EXISTS housing")
# cur.execute("CREATE TABLE housing AS SELECT * FROM housing_raw")
# cur.execute("UPDATE housing SET LotArea   = ? WHERE LotArea   IS NULL", (fill_lot,))
# cur.execute("UPDATE housing SET Bathrooms = ? WHERE Bathrooms IS NULL", (fill_bath,))
# cur.execute("UPDATE housing SET SalePrice = ? WHERE SalePrice IS NULL", (fill_price,))
# conn.commit()

# show("Table check: complete data stored in table 'housing'", """
#     SELECT COUNT(*) AS rows_stored,
#            SUM(LotArea IS NULL OR Bedrooms IS NULL OR Bathrooms IS NULL
#                OR SalePrice IS NULL) AS rows_with_gaps
#     FROM housing""", conn)

# # ---------------------------------------------------------------
# # 2. Filter 1: 2 bedrooms AND 1 bathroom
# #    Filter 2: 3 bedrooms AND 2 bathrooms
# #    -> count, max price, max area
# # ---------------------------------------------------------------
# FILTER_SQL = """
#     SELECT COUNT(*)       AS house_count,
#            MAX(SalePrice) AS max_price,
#            MAX(LotArea)   AS max_area
#     FROM housing
#     WHERE Bedrooms = ? AND Bathrooms = ?"""

# for beds, baths in [(2, 1), (3, 2)]:
#     show(f"{beds} bedrooms and {baths} bathroom(s): count, max price, max area",
#          FILTER_SQL, conn, (beds, baths))
#     show(f"   the matching rows ({beds} bed / {baths} bath)",
#          "SELECT id, LotArea, Bedrooms, Bathrooms, SalePrice FROM housing "
#          "WHERE Bedrooms = ? AND Bathrooms = ? ORDER BY id", conn, (beds, baths))

# # ---------------------------------------------------------------
# # 3. Average lot area for 3, 2, 1 bedrooms x 3, 2, 1 bathrooms
# # ---------------------------------------------------------------
# GRID_SQL = """
#     SELECT Bedrooms,
#            ROUND(AVG(CASE WHEN Bathrooms = 3 THEN LotArea END), 1) AS "3_bath",
#            ROUND(AVG(CASE WHEN Bathrooms = 2 THEN LotArea END), 1) AS "2_bath",
#            ROUND(AVG(CASE WHEN Bathrooms = 1 THEN LotArea END), 1) AS "1_bath",
#            ROUND(AVG(LotArea), 1)                                  AS all_baths
#     FROM {table}
#     WHERE Bedrooms IN (3, 2, 1) AND Bathrooms IN (3, 2, 1)
#     GROUP BY Bedrooms
#     ORDER BY Bedrooms DESC"""

# show("Average lot area: bedrooms (rows) x bathrooms (columns), complete data",
#      GRID_SQL.format(table="housing"), conn)

# show("Average lot area by bedrooms only", """
#     SELECT Bedrooms, COUNT(*) AS houses, ROUND(AVG(LotArea), 1) AS avg_lot_area
#     FROM housing WHERE Bedrooms IN (3, 2, 1) AND Bathrooms IN (3, 2, 1)
#     GROUP BY Bedrooms ORDER BY Bedrooms DESC""", conn)

# show("Average lot area by bathrooms only", """
#     SELECT Bathrooms, COUNT(*) AS houses, ROUND(AVG(LotArea), 1) AS avg_lot_area
#     FROM housing WHERE Bedrooms IN (3, 2, 1) AND Bathrooms IN (3, 2, 1)
#     GROUP BY Bathrooms ORDER BY Bathrooms DESC""", conn)

# # Same grid on the original data (rows with a missing LotArea are simply skipped)
# show("Check: same grid on the ORIGINAL data (missing LotArea ignored)",
#      GRID_SQL.format(table="housing_raw"), conn)

# conn.close()