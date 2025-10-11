import axios from "axios";

const BASE_URL = "http://localhost:8080";

export async function getProducts(){
    const response = axios.get(`${BASE_URL}/seller/products`);
    return await response.data;
};