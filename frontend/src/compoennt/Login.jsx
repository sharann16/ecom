import axios from 'axios'
import React from 'react'
import { useNavigate } from 'react-router-dom'

const Login = () => {
    const [name,setName] = React.useState("")
    const [password,setPassword] = React.useState("")
    const navigate = useNavigate()

    const handleSubmit=()=>{
        navigate('/product')
        
    }


  return (
    <div>

        <input type="text" value={name} onChange={(e) => setName(e.target.value)} placeholder="Name" />
        <input type="password" value={password} onChange={(e) => setPassword(e.target.value)} placeholder="Password" />
        <button onClick={()=>handleSubmit()}>Login</button>
    </div>
  )
}

export default Login
