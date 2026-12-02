import React, { useEffect, useState } from 'react'
import { useForm } from 'react-hook-form';

export default function FilterNavbar(props) {
    let filterProducts = props.filterProductsFunction
    let [categories, setCategories] = useState(null)
    let { register, handleSubmit } = useForm()

    // filter state
    let [categoryName, setCategoryName] = useState("all")
    let [subCategoryName, setSubCategoryName] = useState("all")
    let [sortDirection, setSortDirection] = useState(null)
    let [productName, setProductName] = useState(null)

    // get all categories
    async function getAllCategories() {
        try {
            let response = await fetch("http://localhost:8080/api/v1/get/categories")
            let responseObject = await response.json()
            setCategories(Array.isArray(responseObject.data) ? responseObject.data : [])
        } catch (error) {
            console.error("Failed to load categories:", error)
            setCategories([])
        }
    }

    useEffect(() => {
        getAllCategories()
    }, [])

    function collectFormData(formData) {
        setProductName(formData.name)
    }

    useEffect(() => {
        filterProducts(categoryName, subCategoryName, sortDirection, productName)
    }, [categoryName, subCategoryName, sortDirection, productName])

    // subcategories to show: only from selected category, or all if "all"
    const selectedCategory = categories?.find(c => c.name === categoryName)
    const subCategories = selectedCategory
        ? (selectedCategory.subCategories ?? [])
        : (categories ?? []).flatMap(c => c.subCategories ?? [])

    return (
        <div className='row mt-3'>
            <div className='col-3'>
                <select
                    className="form-select"
                    aria-label="Category"
                    value={categoryName}
                    onChange={(event) => {
                        setCategoryName(event.target.value)
                        setSubCategoryName("all")   // reset subcategory when category changes
                    }}
                >
                    <option value={"all"}>Select Category</option>
                    <option value={"all"}>All</option>
                    {
                        categories
                            ? categories.map(category => (
                                <option value={category.name} key={category.id}>{category.name}</option>
                            ))
                            : <option value={""}>Categories Loading</option>
                    }
                </select>
            </div>

            <div className='col-3'>
                <select
                    className="form-select"
                    aria-label="Sub category"
                    value={subCategoryName}
                    onChange={(event) => { setSubCategoryName(event.target.value) }}
                >
                    <option value={"all"}>Select SubCategory</option>
                    <option value={"all"}>All</option>
                    {
                        categories
                            ? subCategories.map(subCategory => (
                                <option value={subCategory.name} key={subCategory.id}>{subCategory.name}</option>
                            ))
                            : <option value={""}>SubCategories Loading</option>
                    }
                </select>
            </div>

            <div className='col-3'>
                <select
                    className="form-select"
                    aria-label="Sort by price"
                    onChange={(event) => { setSortDirection(event.target.value) }}
                >
                    <option value={"all"}>Sort By Price</option>
                    <option value={"asc"}>Low to High</option>
                    <option value={"desc"}>High to Low</option>
                </select>
            </div>

            <div className="col-3">
                <form onSubmit={handleSubmit(collectFormData)} className='d-flex'>
                    <div className='me-2'>
                        <input
                            type="text"
                            className="form-control"
                            placeholder='Product Name'
                            {...register("name")}
                        />
                    </div>
                    <div>
                        <button type="submit" className="btn btn-primary w-100">Submit</button>
                    </div>
                </form>
            </div>
        </div>
    )
}