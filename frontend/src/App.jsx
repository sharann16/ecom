import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import { BrowserRouter, Route, Routes } from 'react-router-dom'
import Login from './compoennt/Login'
import AllProduct from './compoennt/AllProduct'

function App() {
  const [count, setCount] = useState(0)

  return (
    <BrowserRouter>
    <Routes>
      <Route path='/login' element={<Login/>} />
      <Route path='/product' element={<AllProduct/>} />

    </Routes>
     
    </BrowserRouter>
  )
}

export default App
