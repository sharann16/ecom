
import axios from 'axios'
import React, { useEffect } from 'react'

const AllProduct = () => {

    const [product, setProduct] = React.useState([])


    useEffect(() => {
        axios.get("/user/allproducts").then((res) => {
            setProduct(res.data)
        })
        console.log(product);
    },[])

    if(product.length!==0){
        console.log(product);
    }


  return (
    <div>

        {product.length!==0 && product.map((item)=>(
            <div key={item.id}>
                <h3>{item.pname}</h3>
                <p>{item.description}</p>
            </div>
        ))}
    </div>
  )
}

export default AllProduct
