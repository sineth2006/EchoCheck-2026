import axios from "axios"
import { User } from "../models/User";
const baseUrl = "http://localhost:8080/ecocheck/api/v1/users";

const handleToken = () =>{
    const token = localStorage.getItem("ecoCheckCmjd-2026")
    return "Bearer "+token
}

// const saveUser = async (user: any) => {
//     try{
//         const response = await axios.post(
//             baseUrl,
//             user        
//         );
//         return response.status
//     }catch(err){
//        console.error(err)
//     }

    
// }

const getUsers = async () =>{
    try {
        const response = await axios.get<User[]>(
            `${baseUrl}`,
            {
                headers:{
                    Authorization: handleToken()
                }
            }
        
        );
        return response.data
    } catch (err) {
        console.error(err)
    }
}

const updateUser = async (user: any) => {
    try {
        const response = await axios.patch(
            `${baseUrl}/${user.useId}`,
            user
        );
        if(response.status !== 204){
            throw new Error ("Failed to Update the User")
        }
        return response.status
    } catch (err) {
        console.error(err)
    }
}

    const deleteUser = async (useId: string) => {
        try {
            const response = await axios.delete(
                `${baseUrl}/${useId}`
                
            );
            if (response.status !== 204) {
                throw new Error("Failed to Update the User")
            }
            return response.status
        } catch (err) {
            console.error(err)
        }


}

   const UserService = {
    getUsers,
    updateUser,
    deleteUser
}

export default UserService