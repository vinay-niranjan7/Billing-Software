import { useState } from 'react';
import CategoryForm from '../../components/CategoryForm/CategoryForm';
import CategoryList from '../../components/CategoryList/CategoryList';
import './ManageCategory.css';

const ManageCategory = () => {
    const [editingCategory, setEditingCategory] = useState(null);

    return (
        <div className="category-container text-light">
            <div className="left-column">
                <CategoryForm
                    key={editingCategory?.categoryId || "new"}
                    editingCategory={editingCategory}
                    setEditingCategory={setEditingCategory}
                />
            </div>
            <div className="right-column">
                <CategoryList setEditingCategory={setEditingCategory} />
            </div>
        </div>
    );
};

export default ManageCategory;