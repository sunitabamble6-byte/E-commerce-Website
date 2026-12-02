import React, { useContext, useRef, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { toast } from 'react-toastify'
import { LoggedInUserContext } from '../project_context/LoggedInUserContext'
import FilterNavbar from './FilterNavbar'

export default function Products() {
  let [products, setProducts] = useState([])
  let { userData } = useContext(LoggedInUserContext)
  let navigateTo = useNavigate()
  let latestRequest = useRef(0)

  // FilterNavbar calls this on first load too, so no separate getProducts() is needed
  async function filterProducts(categoryName, subCategoryName, sortDirection, productName) {
    let requestId = ++latestRequest.current
    let urlParams = new URLSearchParams()
    if (categoryName && categoryName !== "all") urlParams.append("categoryName", categoryName)
    if (subCategoryName && subCategoryName !== "all") urlParams.append("subCategoryName", subCategoryName)
    if (sortDirection && sortDirection !== "all") urlParams.append("sortDirection", sortDirection)
    if (productName) urlParams.append("productName", productName)

    try {
      let response = await fetch("http://localhost:8080/api/v1/get/filtered-products?" + urlParams.toString())
      let responseObject = await response.json()
      if (requestId !== latestRequest.current) return   // ignore outdated response
      setProducts(response.ok && Array.isArray(responseObject.data) ? responseObject.data : [])
    } catch (error) {
      console.error("Failed to load products:", error)
      setProducts([])
    }
  }

  async function addToCart(product) {
    if (!userData?.jwtToken) {
      toast.info("Please login to add products to cart")
      navigateTo("/login")                      // ADJUST: your login route
      return
    }
    try {
      // ADJUST: use your real add-to-cart endpoint/method/body
      let response = await fetch(
        `http://localhost:8080/api/v1/customer/add-to-cart/${userData.id}/${product.id}`,
        { method: "post", headers: { "Authorization": `Bearer ${userData.jwtToken}` } }
      )
      let responseObject = await response.json()
      if (response.ok) {
        toast.success(responseObject.message)
        navigateTo("/my-cart")                     // ADJUST: your cart route
      } else {
        toast.error(responseObject.message)
      }
    } catch (error) {
      toast.error("Something went wrong, please try again")
    }
  }

  return (
    <div className='container'>
      <FilterNavbar filterProductsFunction={filterProducts} />
      <div className='row mt-3'>
        {
          products.length > 0
            ? products.map(product => (
              <div className="col-3 mb-3" key={product.id}>
                <div className="card" style={{ width: "15rem" }}>
                  <img
                    src={`http://localhost:8080/api/v1/images/${product.imageName}`}
                    className="card-img-top ms-auto me-auto"
                    alt={product.name}
                    style={{ height: "150px", width: "150px" }}
                  />
                  <div className="card-body">
                    <h5 className="card-title text-capitalize">{product.name}</h5>
                    <h5 className="card-title text-capitalize">₹ {product.price}</h5>
                    <p className="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Ea, officia?</p>
                    <button className="btn btn-primary w-100" onClick={() => addToCart(product)}>
                      Add to cart
                    </button>
                  </div>
                </div>
              </div>
            ))
            : <h4 className='text-center'>No products found</h4>
        }
      </div>
    </div>
  )
}