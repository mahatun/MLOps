import pickle

import numpy as np
import uvicorn
from fastapi import FastAPI, Form, Request
from fastapi.responses import HTMLResponse
from fastapi.staticfiles import StaticFiles
from fastapi.templating import Jinja2Templates
from pydantic import BaseModel

# ===== Load model =====
with open("model.pkl", "rb") as f:
    model = pickle.load(f)

# ===== FastAPI app & templates =====
app = FastAPI(title="Furniture Prediction API")
templates = Jinja2Templates(directory="templates")

# (optional) serve /static for CSS/images if you add them
app.mount("/static", StaticFiles(directory="static"), name="static")

# ===== Pydantic schema for JSON API (kept from previous step) =====
class FurnitureFeatures(BaseModel):
    category: float
    sellable_online: float
    other_colors: float
    depth: float
    height: float
    width: float

@app.get("/", response_class=HTMLResponse)
def home(request: Request):
    # Render the page with empty state
    return templates.TemplateResponse("index.html", {"request": request})

@app.post("/predict-page", response_class=HTMLResponse)
def predict_page(
    request: Request,
    category: float = Form(...),
    sellable_online: float = Form(...),
    other_colors: float = Form(...),
    depth: float = Form(...),
    height: float = Form(...),
    width: float = Form(...)
):
    # Build input in the exact order the model expects
    ordered = [category, sellable_online, other_colors, depth, height, width]
    pred = float(model.predict([ordered])[0])
    # Re-render the same page with the prediction injected
    return templates.TemplateResponse("index.html", {"request": request, "prediction": pred})

# JSON API remains available
@app.post("/predict")
def predict_json(features: FurnitureFeatures):
    data = features.dict()
    ordered = [data[col] for col in model.feature_names_in_]
    pred = float(model.predict([ordered])[0])
    return {"predicted_price": pred}

if __name__ == "__main__":
    uvicorn.run("app_furniture:app", host="0.0.0.0", port=8000, reload=True)
