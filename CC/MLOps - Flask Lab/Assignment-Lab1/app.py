import joblib
import numpy as np
import streamlit as st

model = joblib.load('student_performance_model.joblib')
model_info = joblib.load('model_info.joblib')


st.set_page_config(
    page_title="Student Performance Predictor",
    layout="wide",
    initial_sidebar_state="expanded"
)


st.markdown("""
    <style>
    .main {
        padding: 2rem;
    }
    .stButton > button {
        width: 100%;
        background-color: #4CAF50;
        color: white;
        padding: 10px;
        border-radius: 5px;
        border: none;
    }
    .prediction {
        padding: 20px;
        background-color: #f0f2f6;
        border-radius: 10px;
        margin-top: 20px;
        text-align: center;
    }
    h1 {
        color: #1f77b4;
        text-align: center;
        margin-bottom: 2rem;
    }
    </style>
    """, unsafe_allow_html=True)


st.title("Student Performance Predictor")
st.markdown("Enter student information to predict their exam score.")


col1, col2 = st.columns(2)

with col1:
    
    st.subheader("Personal Information")
    age = st.slider("Age", min_value=15, max_value=25, value=20)
    gender = st.selectbox("Gender", options=["Female", "Male", "Other"])
    
    
    st.subheader("Study Habits")
    study_hours = st.slider("Study Hours per Day", min_value=0.0, max_value=12.0, value=6.0, step=0.5)
    attendance = st.slider("Attendance Percentage", min_value=0, max_value=100, value=80)

with col2:
    
    st.subheader("Lifestyle Factors")
    sleep_hours = st.slider("Sleep Hours", min_value=4.0, max_value=12.0, value=7.0, step=0.5)
    exercise_freq = st.slider("Exercise Days per Week", min_value=0, max_value=7, value=3)
    mental_health = st.slider("Mental Health Rating (1-10)", min_value=1, max_value=10, value=7)
    
   
    st.subheader("Additional Factors")
    part_time = st.selectbox("Part-time Job", options=["No", "Yes"])
    extracurricular = st.selectbox("Extracurricular Activities", options=["No", "Yes"])


st.subheader("Environmental Factors")
col3, col4, col5 = st.columns(3)

with col3:
    social_media = st.slider("Social Media Hours per Day", min_value=0.0, max_value=12.0, value=2.0, step=0.5)
with col4:
    netflix = st.slider("Netflix Hours per Day", min_value=0.0, max_value=12.0, value=2.0, step=0.5)
with col5:
    internet = st.selectbox("Internet Quality", options=["Poor", "Average", "Good"])


st.subheader("Education Background")
diet = st.selectbox("Diet Quality", options=["Poor", "Fair", "Good"])
education = st.selectbox("Parental Education Level", options=["None", "High School", "Bachelor", "Master"])


if st.button("Predict Exam Score"):
   
    gender_male = 1 if gender == "Male" else 0
    gender_other = 1 if gender == "Other" else 0
    part_time_val = 1 if part_time == "Yes" else 0
    extracurricular_val = 1 if extracurricular == "Yes" else 0
    
    
    diet_map = {"Poor": 0, "Fair": 1, "Good": 2}
    education_map = {"None": 0, "High School": 1, "Bachelor": 2, "Master": 3}
    internet_map = {"Poor": 0, "Average": 1, "Good": 2}
    
    
    X_pred = np.array([[
        age, study_hours, social_media, netflix,
        part_time_val, attendance, sleep_hours,
        diet_map[diet], exercise_freq,
        education_map[education], internet_map[internet],
        mental_health, extracurricular_val,
        gender_male, gender_other
    ]])
    
    
    prediction = model.predict(X_pred)[0]
    
    
    st.markdown(f"""
        <div class="prediction">
            <h2>Predicted Exam Score</h2>
            <h1>{prediction:.2f}</h1>
        </div>
    """, unsafe_allow_html=True)
    
   
    st.subheader("Interpretation")
    if prediction >= 90:
        st.success("Excellent! The student is predicted to perform exceptionally well.")
    elif prediction >= 80:
        st.success("Very good! The student is predicted to perform above average.")
    elif prediction >= 70:
        st.info("Good! The student is predicted to perform at an average level.")
    else:
        st.warning("The student might need additional support to improve their performance.")