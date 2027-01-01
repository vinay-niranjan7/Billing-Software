import { useContext } from 'react';
import './Explore.css'
import { AppContext } from '../../context/AppContext';
const Explore = () => {
    const {categories} = useContext(AppContext);
    console.log(categories);
    return (
        <div className="explore-container text-light">
            <div className="left-column">
                <div className="first-row" style={{ overflowY: 'auto' }}>
                        categories
                </div>
                <hr className="horizonatl-line" />
                <div className="second-row" style={{ overflowY: 'auto' }}>
                        items
                </div>
            </div>
            <div className="right-column d-flex flex-column">
                <div className="customer-form-container" style={{ height: '15%' }}>
                        form
                </div>
                <hr className="my-3 text-light" />
                <div className="cart-items-container" style={{ height: '55%', overflowY: 'auto' }}>
                        items
                </div>
                <div className="cart-summary-conatiner" style={{ height: '30%'}}>
                        summaray
                </div>
            </div>
        </div>
    )
}

export default Explore;