/* eslint-disable no-unused-vars */
import axios from "axios";

export const addCategory = async (category) => {
    return await axios.post('http://localhost:8080/api/v1.0/categories', category);
}

export const deleteCategory = async (categoryId) => {
    return await axios.delete(`http://localhost:8080/api/v1.0/categories/${categoryId}`);
}

export const fetchCategories = async () => {
    return await axios.get('http://localhost:8080/api/v1.0/categories');
}

export const editCategory = async (categoryId, category) => {
    return await axios.put(`http://localhost:8080/api/v1.0/categories/${categoryId}`, category);
}