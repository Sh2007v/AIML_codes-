import pandas as pd

df = pd.read_csv("house_prices.csv")
# print(df.isnull().sum())



# df["LotArea"]   = df["LotArea"].fillna(df["LotArea"].median())     # 7 gaps  -> 6676
# df["SalePrice"] = df["SalePrice"].fillna(df["SalePrice"].median()) # 2 gaps  -> 174137
# df["Bathrooms"] = df["Bathrooms"].fillna(df["Bathrooms"].mode()[0])# 1 gap   -> 2

# df = df.astype(int)          # back to whole numbers (the columns became decimals)
# print(df.isnull().sum()) 

# # 1. Typos: 30 bathrooms is really 3 (an extra zero)
# cur.execute("UPDATE housing_fixed SET Bathrooms = Bathrooms / 10 WHERE Bathrooms > 10")

# # 2. Duplicates: keep the first copy of each repeated row, delete the later ones
# cur.execute("""DELETE FROM housing_fixed
#                WHERE id NOT IN (SELECT MIN(id) FROM housing_fixed
#                                 GROUP BY LotArea, Bedrooms, Bathrooms, SalePrice)""")