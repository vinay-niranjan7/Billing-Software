import { assets } from "../../assets/assets";
import { useContext, useEffect, useState } from "react";
import { AppContext } from '../../context/AppContext.jsx'
import toast from "react-hot-toast";
import { addCategory, editCategory } from "../../service/CategoryService.js";

const CategoryForm = ({ editingCategory, setEditingCategory }) => {
    const { setCategories, categories } = useContext(AppContext);
    const [loading, setLoading] = useState(false);
    const [image, setImage] = useState(false);
    const [data, setData] = useState({
        name: "",
        description: "",
        bgColor: "#2c2c2c",
    });

    const resetForm = () => {
        setData({
            name: "",
            description: "",
            bgColor: "#2c2c2c",
        });
        setImage(false);
    };

    useEffect(() => {
        if (editingCategory) {
            setData({
                name: editingCategory.name,
                description: editingCategory.description,
                bgColor: editingCategory.bgColor,
            });
            setImage(false);
        } else {
            resetForm();
        }
    }, [editingCategory]);

    const onChangeHandler = (e) => {
        const value = e.target.value;
        const name = e.target.name;
        setData((data) => ({ ...data, [name]: value }));
    }

    const onSubmitHandler = async (e) => {
        e.preventDefault();
        if (!editingCategory && !image) {
            toast.error("Select image for category");
            return;
        }
        setLoading(true);
        const formData = new FormData();
        formData.append("category", JSON.stringify(data));
        if (image) {
            formData.append("file", image);
        }
        try {
            if (editingCategory) {
                const response = await editCategory(editingCategory.categoryId, formData);
                if (response.status === 200) {
                    const updatedCategories = categories.map((cat) =>
                        cat.categoryId === editingCategory.categoryId ? response.data : cat
                    );
                    setCategories(updatedCategories);
                    toast.success("Category updated");
                    setEditingCategory(null);
                    resetForm();
                }
            } else {
                const response = await addCategory(formData);
                if (response.status === 201) {
                    setCategories([...categories, response.data]);
                    toast.success("Category added");
                    resetForm();
                }
            }
        } catch (err) {
            console.error(err);
            toast.error(editingCategory ? "Error updating category" : "Error adding category");
        } finally {
            setLoading(false);
        }
    }

    const previewSrc = image
        ? URL.createObjectURL(image)
        : editingCategory?.imgUrl || assets.upload;

    return (
        <div className="mx-2 mt-2">
            <div className="row">
                <div className="card col-md-12 form-container">
                    <div className="card-body">
                        <form onSubmit={onSubmitHandler}>
                            <div className="mb-3">
                                <label htmlFor="image" className="form-label">
                                    <img src={previewSrc} alt="" width={48} />
                                </label>
                                <input
                                    type="file"
                                    name="image"
                                    id="image"
                                    className="form-control"
                                    hidden
                                    onChange={(e) => setImage(e.target.files[0])}
                                />
                            </div>
                            <div className="mb-3">
                                <label htmlFor="name" className="form-label">Name</label>
                                <input
                                    type="text"
                                    name="name"
                                    id="name"
                                    className="form-control"
                                    placeholder="Category Name"
                                    onChange={onChangeHandler}
                                    value={data.name}
                                />
                            </div>
                            <div className="mb-3">
                                <label htmlFor="description" className="form-label">Description</label>
                                <textarea
                                    name="description"
                                    id="description"
                                    className="form-control"
                                    placeholder="Write description here..."
                                    rows="5"
                                    onChange={onChangeHandler}
                                    value={data.description}
                                />
                            </div>
                            <div className="mb-3">
                                <label htmlFor="bgColor" className="form-label">Background Color</label>
                                <br />
                                <input
                                    type="color"
                                    name="bgColor"
                                    id="bgColor"
                                    onChange={onChangeHandler}
                                    value={data.bgColor}
                                />
                            </div>
                            <button
                                type="submit"
                                disabled={loading}
                                className="btn btn-warning w-100"
                            >
                                {loading ? "Loading..." : editingCategory ? "Update" : "Submit"}
                            </button>
                            {editingCategory && (
                                <button
                                    type="button"
                                    className="btn btn-secondary w-100 mt-2"
                                    onClick={() => setEditingCategory(null)}
                                >
                                    Cancel
                                </button>
                            )}
                        </form>
                    </div>
                </div>
            </div>
        </div>
    )
}

export default CategoryForm;