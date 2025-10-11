import React, {useState, useEffect} from 'react'
import { getProducts } from '../api'

const ProductList = () => {
    const[products, setProducts] = useState([]);

    useEffect(()=>{
        setProducts(getProducts());
        console.log(products);
    },[])
  return (
    <>
        <h1>Products</h1>
        <ul>
            {
                // products.map((p,index)=><li key={index}>{p}</li>)
            }
        </ul>
    </>
  )
}

export default ProductList