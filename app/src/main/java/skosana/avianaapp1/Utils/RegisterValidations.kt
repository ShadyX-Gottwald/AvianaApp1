package skosana.avianaapp1.Utils

import skosana.avianaapp1.Domain.DTOs.RegisterUserDTO

class RegisterValidations {

    companion object {

        fun ValidDetails(user: RegisterUserDTO):Boolean {
            return user.Email.contains("@")
        }
    }
}