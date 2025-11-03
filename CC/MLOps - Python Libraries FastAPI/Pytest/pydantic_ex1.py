from pydantic import BaseModel, ValidationError, field_validator

class UserModel(BaseModel):
    name: str
    username: str
    password1: str
    password2: str

    
    @field_validator("name")
    @classmethod
    def name_must_contain_space(cls, v):
        if " " not in v:
            raise ValueError("must contain a space")
        return v.title()  # capitalize name

    
    @field_validator("password2")
    @classmethod
    def passwords_match(cls, v, info):
        # "info.data" gives access to previous fields in v2
        if "password1" in info.data and v != info.data["password1"]:
            raise ValueError("passwords do not match")
        return v

    
    @field_validator("username")
    @classmethod
    def username_alphanumeric(cls, v):
        if not v.isalnum():
            raise ValueError("must be alphanumeric")
        return v



user = UserModel(
    name="samuel colvin",
    username="scolvin",
    password1="zxcvbn",
    password2="zxcvbn",
)
print(user)


try:
    UserModel(
        name="samuel",
        username="scolvin",
        password1="zxcvbn",
        password2="zxcvbn2",
    )
except ValidationError as e:
    print(e)
