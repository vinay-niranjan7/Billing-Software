import './ManageStaff.css'
import StaffForm from '../../components/StaffForm/StaffForm';
import StaffList from '../../components/StaffList/StaffList';

const ManageStaff = () => {
    return(
        <div className="staff-container text-light">
            <div className="left-column">
                <StaffForm/>
            </div>
            <div className="right-column">
                <StaffList/>
            </div>
        </div>
    )
}

export default ManageStaff;