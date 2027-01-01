import { Route, Routes } from "react-router-dom"
import Menubar from "./components/Menubar"
import Dashboard from "./pages/Dashboard/Dashboard"
import ManageCategory from "./pages/ManageCategory/ManageCategory"
import ManageStaff from "./pages/ManageStaff/ManageStaff"
import ManageItems from './pages/ManageItems/ManageItems'
import Explore from "./pages/Explore/Explore"
import { Toaster } from "react-hot-toast"
const App = () => {
  return (
    <div>
      <Toaster/>
      <Menubar/>
      <Routes>
          <Route path="/dashboard" element={<Dashboard/>}/>
          <Route path="/category" element={<ManageCategory/>}/>
          <Route path="/staff" element={<ManageStaff/>}/>
          <Route path="/items" element={<ManageItems/>}/>
          <Route path="/explore" element={<Explore/>}/>
          <Route path="/" element={<Dashboard/>}/>
      </Routes>
    </div>
  )
}

export default App
